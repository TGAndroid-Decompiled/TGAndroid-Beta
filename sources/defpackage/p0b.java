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
public final class p0b extends no9 {
    public final Context c;
    public tja e;
    public int n;
    public final byte r;
    public int s;
    public final s1b w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public p0b(s1b s1bVar, Context context, int i) {
        this.w = s1bVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final vh7 E(int i) {
        if (i < this.d.size()) {
            return (vh7) this.d.get(i);
        }
        return (vh7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (!dm3.B(j)) {
            if (this.h != 0) {
                eVar.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
            }
            if (str != null && str.length() != 0) {
                pad padVar = new pad();
                padVar.limit = 50;
                padVar.offset_id = i;
                byte b = this.r;
                if (b == 1) {
                    padVar.filter = new TLRPC.TL_inputMessagesFilterDocument();
                } else if (b == 3) {
                    padVar.filter = new TLRPC.TL_inputMessagesFilterUrl();
                } else if (b == 4) {
                    padVar.filter = new TLRPC.TL_inputMessagesFilterMusic();
                }
                padVar.q = str;
                padVar.peer = eVar.getMessagesController().n1(j);
                if (j2 != 0) {
                    int i2 = (j > eVar.getUserConfig().e() ? 1 : (j == eVar.getUserConfig().e() ? 0 : -1));
                    int i3 = padVar.flags;
                    if (i2 == 0) {
                        padVar.flags = i3 | 4;
                        padVar.saved_peer_id = eVar.getMessagesController().n1(j2);
                    } else {
                        padVar.flags = i3 | 2;
                        padVar.top_msg_id = (int) j2;
                    }
                }
                if (padVar.peer == null) {
                    return;
                }
                int i4 = this.n + 1;
                this.n = i4;
                this.s++;
                this.h = eVar.getConnectionsManager().sendRequest(padVar, new wm7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        tja tjaVar = this.e;
        if (tjaVar != null) {
            an.r(tjaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        s1b s1bVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    s1bVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            o0b[] o0bVarArr = s1bVar.b0;
            if (i < o0bVarArr.length) {
                o0b o0bVar = o0bVarArr[i];
                if (o0bVar.y == this.r) {
                    o0bVar.r.e(true, z);
                }
                i++;
            } else {
                tja tjaVar2 = new tja(this, str, (byte) 17);
                this.e = tjaVar2;
                an.i3(tjaVar2, 300L);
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
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = pp9Var.a;
        s1b s1bVar = this.w;
        long j = s1bVar.c1;
        SparseArray[] sparseArrayArr = s1bVar.S0;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof rxa) {
                rxa rxaVar = (rxa) view;
                vh7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                rxaVar.c(E, z3);
                if (s1bVar.r1) {
                    if (vh7.E0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.i1()) >= 0) {
                        z4 = true;
                    }
                    rxaVar.b(z4, !s1bVar.U0);
                    return;
                }
                rxaVar.b(false, !s1bVar.U0);
            }
        } else if (b == 3) {
            if (view instanceof uxa) {
                uxa uxaVar = (uxa) view;
                vh7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                uxaVar.H = z2;
                uxaVar.e();
                uxaVar.f0 = E2;
                uxaVar.requestLayout();
                if (s1bVar.r1) {
                    if (vh7.E0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.i1()) >= 0) {
                        z4 = true;
                    }
                    uxaVar.f(z4, !s1bVar.U0);
                    return;
                }
                uxaVar.f(false, !s1bVar.U0);
            }
        } else if (b == 4 && (view instanceof nxa)) {
            nxa nxaVar = (nxa) view;
            vh7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            nxaVar.f(E3, z);
            if (s1bVar.r1) {
                if (vh7.E0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.i1()) >= 0) {
                    z4 = true;
                }
                nxaVar.e(z4, !s1bVar.U0);
                return;
            }
            nxaVar.e(false, !s1bVar.U0);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout ip4Var;
        s1b s1bVar = this.w;
        krd krdVar = s1bVar.u1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            ip4Var = new rxa(0, krdVar, context);
        } else if (b == 4) {
            ip4Var = new ip4(this, context, krdVar, (byte) 1);
        } else {
            uxa uxaVar = new uxa(0, krdVar, context);
            uxaVar.setDelegate(s1bVar.J1);
            ip4Var = uxaVar;
        }
        ip4Var.setLayoutParams(new bp9(-1, -2));
        return new pp9(ip4Var);
    }
}
