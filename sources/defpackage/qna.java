package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qna extends lc9 {
    public final Context c;
    public kca e;
    public int n;
    public final byte r;
    public int s;
    public final uoa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public qna(uoa uoaVar, Context context, int i) {
        this.w = uoaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final t87 E(int i) {
        if (i < this.d.size()) {
            return (t87) this.d.get(i);
        }
        return (t87) this.f.get(i - this.d.size());
    }

    public final void F(final int i, long j, long j2, final String str) {
        e eVar = this.w.y1;
        if (!uh3.B(j)) {
            if (this.h != 0) {
                eVar.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
            }
            if (str != null && str.length() != 0) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.limit = 50;
                tL_messages_search.offset_id = i;
                byte b = this.r;
                if (b == 1) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
                } else if (b == 3) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
                } else if (b == 4) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
                }
                tL_messages_search.q = str;
                tL_messages_search.peer = eVar.getMessagesController().j1(j);
                if (j2 != 0) {
                    int i2 = (j > eVar.getUserConfig().e() ? 1 : (j == eVar.getUserConfig().e() ? 0 : -1));
                    int i3 = tL_messages_search.flags;
                    if (i2 == 0) {
                        tL_messages_search.flags = i3 | 4;
                        tL_messages_search.saved_peer_id = eVar.getMessagesController().j1(j2);
                    } else {
                        tL_messages_search.flags = i3 | 2;
                        tL_messages_search.top_msg_id = (int) j2;
                    }
                }
                if (tL_messages_search.peer == null) {
                    return;
                }
                final int i4 = this.n + 1;
                this.n = i4;
                this.s++;
                this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList = new ArrayList();
                        qna qnaVar = qna.this;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            for (int i5 = 0; i5 < messages_messages.messages.size(); i5++) {
                                TLRPC.Message message = messages_messages.messages.get(i5);
                                int i6 = i;
                                if (i6 == 0 || message.id <= i6) {
                                    arrayList.add(new t87(qnaVar.w.y1.getCurrentAccount(), message, false, true));
                                }
                            }
                        }
                        ol.d3(new tka(qnaVar, i4, arrayList, str, (byte) 3));
                    }
                }, 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        kca kcaVar = this.e;
        if (kcaVar != null) {
            ol.r(kcaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        uoa uoaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    uoaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            ona[] onaVarArr = uoaVar.n0;
            if (i < onaVarArr.length) {
                ona onaVar = onaVarArr[i];
                if (onaVar.F == this.r) {
                    onaVar.w.e(true, z);
                }
                i++;
            } else {
                kca kcaVar2 = new kca(this, str, (byte) 12);
                this.e = kcaVar2;
                ol.e3(kcaVar2, 300L);
                return;
            }
        }
    }

    @Override
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        if (size2 != 0) {
            return size + size2;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        return 24;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = pd9Var.a;
        uoa uoaVar = this.w;
        long j = uoaVar.m1;
        SparseArray[] sparseArrayArr = uoaVar.c1;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof oka) {
                oka okaVar = (oka) view;
                t87 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                okaVar.c(E, z3);
                if (uoaVar.F1) {
                    if (t87.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.e1()) >= 0) {
                        z4 = true;
                    }
                    okaVar.b(z4, !uoaVar.e1);
                    return;
                }
                okaVar.b(false, !uoaVar.e1);
            }
        } else if (b == 3) {
            if (view instanceof rka) {
                rka rkaVar = (rka) view;
                t87 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rkaVar.E = z2;
                rkaVar.e();
                rkaVar.c0 = E2;
                rkaVar.requestLayout();
                if (uoaVar.F1) {
                    if (t87.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.e1()) >= 0) {
                        z4 = true;
                    }
                    rkaVar.f(z4, !uoaVar.e1);
                    return;
                }
                rkaVar.f(false, !uoaVar.e1);
            }
        } else if (b == 4 && (view instanceof kka)) {
            kka kkaVar = (kka) view;
            t87 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            kkaVar.f(E3, z);
            if (uoaVar.F1) {
                if (t87.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.e1()) >= 0) {
                    z4 = true;
                }
                kkaVar.e(z4, !uoaVar.e1);
                return;
            }
            kkaVar.e(false, !uoaVar.e1);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout oj4Var;
        uoa uoaVar = this.w;
        stb stbVar = uoaVar.I1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            oj4Var = new oka(0, stbVar, context);
        } else if (b == 4) {
            oj4Var = new oj4(this, context, stbVar, (byte) 1);
        } else {
            rka rkaVar = new rka(0, stbVar, context);
            rkaVar.setDelegate(uoaVar.W1);
            oj4Var = rkaVar;
        }
        oj4Var.setLayoutParams(new bd9(-1, -2));
        return new pd9(oj4Var);
    }
}
