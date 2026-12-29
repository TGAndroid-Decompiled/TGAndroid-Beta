package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class mra extends bh9 {
    public final Context c;
    public t8a e;
    public int n;
    public final byte r;
    public int s;
    public final nsa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public mra(nsa nsaVar, Context context, int i) {
        this.w = nsaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final dc7 E(int i) {
        if (i < this.d.size()) {
            return (dc7) this.d.get(i);
        }
        return (dc7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (!gj3.B(j)) {
            if (this.h != 0) {
                eVar.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
            }
            if (str != null && str.length() != 0) {
                k5e k5eVar = new k5e();
                k5eVar.limit = 50;
                k5eVar.offset_id = i;
                byte b = this.r;
                if (b == 1) {
                    k5eVar.filter = new TLObject();
                } else if (b == 3) {
                    k5eVar.filter = new TLObject();
                } else if (b == 4) {
                    k5eVar.filter = new TLObject();
                }
                k5eVar.q = str;
                k5eVar.peer = eVar.getMessagesController().n1(j);
                if (j2 != 0) {
                    int i2 = (j > eVar.getUserConfig().e() ? 1 : (j == eVar.getUserConfig().e() ? 0 : -1));
                    int i3 = k5eVar.flags;
                    if (i2 == 0) {
                        k5eVar.flags = i3 | 4;
                        k5eVar.saved_peer_id = eVar.getMessagesController().n1(j2);
                    } else {
                        k5eVar.flags = i3 | 2;
                        k5eVar.top_msg_id = (int) j2;
                    }
                }
                if (k5eVar.peer == null) {
                    return;
                }
                int i4 = this.n + 1;
                this.n = i4;
                this.s++;
                this.h = eVar.getConnectionsManager().sendRequest(k5eVar, new yg7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        t8a t8aVar = this.e;
        if (t8aVar != null) {
            nm.r(t8aVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        nsa nsaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    nsaVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            lra[] lraVarArr = nsaVar.b0;
            if (i < lraVarArr.length) {
                lra lraVar = lraVarArr[i];
                if (lraVar.y == this.r) {
                    lraVar.r.e(true, z);
                }
                i++;
            } else {
                t8a t8aVar2 = new t8a(this, str, (byte) 19);
                this.e = t8aVar2;
                nm.i3(t8aVar2, 300L);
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
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = ci9Var.a;
        nsa nsaVar = this.w;
        long j = nsaVar.c1;
        SparseArray[] sparseArrayArr = nsaVar.S0;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof cpa) {
                cpa cpaVar = (cpa) view;
                dc7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                cpaVar.c(E, z3);
                if (nsaVar.r1) {
                    if (dc7.E0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.j1()) >= 0) {
                        z4 = true;
                    }
                    cpaVar.b(z4, !nsaVar.U0);
                    return;
                }
                cpaVar.b(false, !nsaVar.U0);
            }
        } else if (b == 3) {
            if (view instanceof fpa) {
                fpa fpaVar = (fpa) view;
                dc7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fpaVar.H = z2;
                fpaVar.e();
                fpaVar.f0 = E2;
                fpaVar.requestLayout();
                if (nsaVar.r1) {
                    if (dc7.E0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.j1()) >= 0) {
                        z4 = true;
                    }
                    fpaVar.f(z4, !nsaVar.U0);
                    return;
                }
                fpaVar.f(false, !nsaVar.U0);
            }
        } else if (b == 4 && (view instanceof yoa)) {
            yoa yoaVar = (yoa) view;
            dc7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            yoaVar.f(E3, z);
            if (nsaVar.r1) {
                if (dc7.E0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.j1()) >= 0) {
                    z4 = true;
                }
                yoaVar.e(z4, !nsaVar.U0);
                return;
            }
            yoaVar.e(false, !nsaVar.U0);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout ql4Var;
        nsa nsaVar = this.w;
        ule uleVar = nsaVar.u1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            ql4Var = new cpa(0, uleVar, context);
        } else if (b == 4) {
            ql4Var = new ql4(this, context, uleVar, (byte) 2);
        } else {
            fpa fpaVar = new fpa(0, uleVar, context);
            fpaVar.setDelegate(nsaVar.J1);
            ql4Var = fpaVar;
        }
        ql4Var.setLayoutParams(new oh9(-1, -2));
        return new ci9(ql4Var);
    }
}
