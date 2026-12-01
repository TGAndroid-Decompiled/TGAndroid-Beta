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
public final class bna extends tb9 {
    public final Context c;
    public vba e;
    public int n;
    public final byte r;
    public int s;
    public final foa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public bna(foa foaVar, Context context, int i) {
        this.w = foaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final z77 E(int i) {
        if (i < this.d.size()) {
            return (z77) this.d.get(i);
        }
        return (z77) this.f.get(i - this.d.size());
    }

    public final void F(final int i, long j, long j2, final String str) {
        e eVar = this.w.y1;
        if (!bh3.B(j)) {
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
                        bna bnaVar = bna.this;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            for (int i5 = 0; i5 < messages_messages.messages.size(); i5++) {
                                TLRPC.Message message = messages_messages.messages.get(i5);
                                int i6 = i;
                                if (i6 == 0 || message.id <= i6) {
                                    arrayList.add(new z77(bnaVar.w.y1.getCurrentAccount(), message, false, true));
                                }
                            }
                        }
                        gl.d3(new dka(bnaVar, i4, arrayList, str, (byte) 3));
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
        vba vbaVar = this.e;
        if (vbaVar != null) {
            gl.r(vbaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        foa foaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    foaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            zma[] zmaVarArr = foaVar.n0;
            if (i < zmaVarArr.length) {
                zma zmaVar = zmaVarArr[i];
                if (zmaVar.F == this.r) {
                    zmaVar.w.e(true, z);
                }
                i++;
            } else {
                vba vbaVar2 = new vba(this, str, (byte) 12);
                this.e = vbaVar2;
                gl.e3(vbaVar2, 300L);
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
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = zc9Var.a;
        foa foaVar = this.w;
        long j = foaVar.m1;
        SparseArray[] sparseArrayArr = foaVar.c1;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof yja) {
                yja yjaVar = (yja) view;
                z77 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yjaVar.c(E, z3);
                if (foaVar.F1) {
                    if (z77.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.e1()) >= 0) {
                        z4 = true;
                    }
                    yjaVar.b(z4, !foaVar.e1);
                    return;
                }
                yjaVar.b(false, !foaVar.e1);
            }
        } else if (b == 3) {
            if (view instanceof bka) {
                bka bkaVar = (bka) view;
                z77 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bkaVar.E = z2;
                bkaVar.e();
                bkaVar.c0 = E2;
                bkaVar.requestLayout();
                if (foaVar.F1) {
                    if (z77.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.e1()) >= 0) {
                        z4 = true;
                    }
                    bkaVar.f(z4, !foaVar.e1);
                    return;
                }
                bkaVar.f(false, !foaVar.e1);
            }
        } else if (b == 4 && (view instanceof uja)) {
            uja ujaVar = (uja) view;
            z77 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ujaVar.f(E3, z);
            if (foaVar.F1) {
                if (z77.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.e1()) >= 0) {
                    z4 = true;
                }
                ujaVar.e(z4, !foaVar.e1);
                return;
            }
            ujaVar.e(false, !foaVar.e1);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout ti4Var;
        foa foaVar = this.w;
        atb atbVar = foaVar.I1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            ti4Var = new yja(0, atbVar, context);
        } else if (b == 4) {
            ti4Var = new ti4(this, context, atbVar, (byte) 1);
        } else {
            bka bkaVar = new bka(0, atbVar, context);
            bkaVar.setDelegate(foaVar.W1);
            ti4Var = bkaVar;
        }
        ti4Var.setLayoutParams(new lc9(-1, -2));
        return new zc9(ti4Var);
    }
}
