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
public final class vla extends qa9 {
    public final Context c;
    public yaa e;
    public int n;
    public final byte r;
    public int s;
    public final yma w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public vla(yma ymaVar, Context context, int i) {
        this.w = ymaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final a77 E(int i) {
        if (i < this.d.size()) {
            return (a77) this.d.get(i);
        }
        return (a77) this.f.get(i - this.d.size());
    }

    public final void F(final int i, long j, long j2, final String str) {
        e eVar = this.w.y1;
        if (!ig3.B(j)) {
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
                        vla vlaVar = vla.this;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            for (int i5 = 0; i5 < messages_messages.messages.size(); i5++) {
                                TLRPC.Message message = messages_messages.messages.get(i5);
                                int i6 = i;
                                if (i6 == 0 || message.id <= i6) {
                                    arrayList.add(new a77(vlaVar.w.y1.getCurrentAccount(), message, false, true));
                                }
                            }
                        }
                        hl.d3(new lja((byte) 2, i4, str, vlaVar, arrayList));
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
        yaa yaaVar = this.e;
        if (yaaVar != null) {
            hl.r(yaaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        yma ymaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    ymaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            tla[] tlaVarArr = ymaVar.n0;
            if (i < tlaVarArr.length) {
                tla tlaVar = tlaVarArr[i];
                if (tlaVar.F == this.r) {
                    tlaVar.w.e(true, z);
                }
                i++;
            } else {
                yaa yaaVar2 = new yaa(this, str, (byte) 11);
                this.e = yaaVar2;
                hl.e3(yaaVar2, 300L);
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
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = ub9Var.a;
        yma ymaVar = this.w;
        long j = ymaVar.m1;
        SparseArray[] sparseArrayArr = ymaVar.c1;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof sia) {
                sia siaVar = (sia) view;
                a77 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                siaVar.c(E, z3);
                if (ymaVar.F1) {
                    if (a77.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.e1()) >= 0) {
                        z4 = true;
                    }
                    siaVar.b(z4, !ymaVar.e1);
                    return;
                }
                siaVar.b(false, !ymaVar.e1);
            }
        } else if (b == 3) {
            if (view instanceof via) {
                via viaVar = (via) view;
                a77 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                viaVar.E = z2;
                viaVar.e();
                viaVar.c0 = E2;
                viaVar.requestLayout();
                if (ymaVar.F1) {
                    if (a77.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.e1()) >= 0) {
                        z4 = true;
                    }
                    viaVar.f(z4, !ymaVar.e1);
                    return;
                }
                viaVar.f(false, !ymaVar.e1);
            }
        } else if (b == 4 && (view instanceof oia)) {
            oia oiaVar = (oia) view;
            a77 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            oiaVar.f(E3, z);
            if (ymaVar.F1) {
                if (a77.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.e1()) >= 0) {
                    z4 = true;
                }
                oiaVar.e(z4, !ymaVar.e1);
                return;
            }
            oiaVar.e(false, !ymaVar.e1);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout vh4Var;
        yma ymaVar = this.w;
        trb trbVar = ymaVar.I1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            vh4Var = new sia(0, trbVar, context);
        } else if (b == 4) {
            vh4Var = new vh4(this, context, trbVar, (byte) 1);
        } else {
            via viaVar = new via(0, trbVar, context);
            viaVar.setDelegate(ymaVar.W1);
            vh4Var = viaVar;
        }
        vh4Var.setLayoutParams(new gb9(-1, -2));
        return new ub9(vh4Var);
    }
}
