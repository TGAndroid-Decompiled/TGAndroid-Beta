package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lra extends cg9 {
    public final Context c;
    public ara e;
    public int n;
    public final byte r;
    public int s;
    public final qsa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public lra(qsa qsaVar, Context context, int i) {
        this.w = qsaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final ab7 E(int i) {
        if (i < this.d.size()) {
            return (ab7) this.d.get(i);
        }
        return (ab7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (!si3.B(j)) {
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
                int i4 = this.n + 1;
                this.n = i4;
                this.s++;
                this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new yf7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        ara araVar = this.e;
        if (araVar != null) {
            bm.r(araVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        qsa qsaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    qsaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            kra[] kraVarArr = qsaVar.n0;
            if (i < kraVarArr.length) {
                kra kraVar = kraVarArr[i];
                if (kraVar.F == this.r) {
                    kraVar.w.e(true, z);
                }
                i++;
            } else {
                ara araVar2 = new ara(this, str, (byte) 1);
                this.e = araVar2;
                bm.g3(araVar2, 300L);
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
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = eh9Var.a;
        qsa qsaVar = this.w;
        long j = qsaVar.m1;
        SparseArray[] sparseArrayArr = qsaVar.c1;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof ioa) {
                ioa ioaVar = (ioa) view;
                ab7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ioaVar.c(E, z3);
                if (qsaVar.F1) {
                    if (ab7.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.f1()) >= 0) {
                        z4 = true;
                    }
                    ioaVar.b(z4, !qsaVar.e1);
                    return;
                }
                ioaVar.b(false, !qsaVar.e1);
            }
        } else if (b == 3) {
            if (view instanceof loa) {
                loa loaVar = (loa) view;
                ab7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                loaVar.E = z2;
                loaVar.e();
                loaVar.c0 = E2;
                loaVar.requestLayout();
                if (qsaVar.F1) {
                    if (ab7.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.f1()) >= 0) {
                        z4 = true;
                    }
                    loaVar.f(z4, !qsaVar.e1);
                    return;
                }
                loaVar.f(false, !qsaVar.e1);
            }
        } else if (b == 4 && (view instanceof eoa)) {
            eoa eoaVar = (eoa) view;
            ab7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            eoaVar.f(E3, z);
            if (qsaVar.F1) {
                if (ab7.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.f1()) >= 0) {
                    z4 = true;
                }
                eoaVar.e(z4, !qsaVar.e1);
                return;
            }
            eoaVar.e(false, !qsaVar.e1);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout sk4Var;
        qsa qsaVar = this.w;
        yxb yxbVar = qsaVar.I1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            sk4Var = new ioa(0, yxbVar, context);
        } else if (b == 4) {
            sk4Var = new sk4(this, context, yxbVar, (byte) 1);
        } else {
            loa loaVar = new loa(0, yxbVar, context);
            loaVar.setDelegate(qsaVar.Y1);
            sk4Var = loaVar;
        }
        sk4Var.setLayoutParams(new qg9(-1, -2));
        return new eh9(sk4Var);
    }
}
