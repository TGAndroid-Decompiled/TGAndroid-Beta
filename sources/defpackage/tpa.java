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
public final class tpa extends jf9 {
    public final Context c;
    public mda e;
    public int n;
    public final byte r;
    public int s;
    public final uqa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public tpa(uqa uqaVar, Context context, int i) {
        this.w = uqaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final xa7 E(int i) {
        if (i < this.d.size()) {
            return (xa7) this.d.get(i);
        }
        return (xa7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (!fj3.B(j)) {
            if (this.h != 0) {
                eVar.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
            }
            if (str != null && str.length() != 0) {
                n2e n2eVar = new n2e();
                n2eVar.limit = 50;
                n2eVar.offset_id = i;
                byte b = this.r;
                if (b == 1) {
                    n2eVar.filter = new TLObject();
                } else if (b == 3) {
                    n2eVar.filter = new TLObject();
                } else if (b == 4) {
                    n2eVar.filter = new TLObject();
                }
                n2eVar.q = str;
                n2eVar.peer = eVar.getMessagesController().n1(j);
                if (j2 != 0) {
                    int i2 = (j > eVar.getUserConfig().e() ? 1 : (j == eVar.getUserConfig().e() ? 0 : -1));
                    int i3 = n2eVar.flags;
                    if (i2 == 0) {
                        n2eVar.flags = i3 | 4;
                        n2eVar.saved_peer_id = eVar.getMessagesController().n1(j2);
                    } else {
                        n2eVar.flags = i3 | 2;
                        n2eVar.top_msg_id = (int) j2;
                    }
                }
                if (n2eVar.peer == null) {
                    return;
                }
                int i4 = this.n + 1;
                this.n = i4;
                this.s++;
                this.h = eVar.getConnectionsManager().sendRequest(n2eVar, new rf7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        mda mdaVar = this.e;
        if (mdaVar != null) {
            nm.r(mdaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        uqa uqaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    uqaVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            spa[] spaVarArr = uqaVar.b0;
            if (i < spaVarArr.length) {
                spa spaVar = spaVarArr[i];
                if (spaVar.y == this.r) {
                    spaVar.r.e(true, z);
                }
                i++;
            } else {
                mda mdaVar2 = new mda(this, str, (byte) 14);
                this.e = mdaVar2;
                nm.i3(mdaVar2, 300L);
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
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = kg9Var.a;
        uqa uqaVar = this.w;
        long j = uqaVar.c1;
        SparseArray[] sparseArrayArr = uqaVar.S0;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof hna) {
                hna hnaVar = (hna) view;
                xa7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                hnaVar.c(E, z3);
                if (uqaVar.r1) {
                    if (xa7.E0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.j1()) >= 0) {
                        z4 = true;
                    }
                    hnaVar.b(z4, !uqaVar.U0);
                    return;
                }
                hnaVar.b(false, !uqaVar.U0);
            }
        } else if (b == 3) {
            if (view instanceof kna) {
                kna knaVar = (kna) view;
                xa7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                knaVar.H = z2;
                knaVar.e();
                knaVar.f0 = E2;
                knaVar.requestLayout();
                if (uqaVar.r1) {
                    if (xa7.E0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.j1()) >= 0) {
                        z4 = true;
                    }
                    knaVar.f(z4, !uqaVar.U0);
                    return;
                }
                knaVar.f(false, !uqaVar.U0);
            }
        } else if (b == 4 && (view instanceof dna)) {
            dna dnaVar = (dna) view;
            xa7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            dnaVar.f(E3, z);
            if (uqaVar.r1) {
                if (xa7.E0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.j1()) >= 0) {
                    z4 = true;
                }
                dnaVar.e(z4, !uqaVar.U0);
                return;
            }
            dnaVar.e(false, !uqaVar.U0);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout pl4Var;
        uqa uqaVar = this.w;
        wie wieVar = uqaVar.u1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            pl4Var = new hna(0, wieVar, context);
        } else if (b == 4) {
            pl4Var = new pl4(this, context, wieVar, (byte) 2);
        } else {
            kna knaVar = new kna(0, wieVar, context);
            knaVar.setDelegate(uqaVar.J1);
            pl4Var = knaVar;
        }
        pl4Var.setLayoutParams(new wf9(-1, -2));
        return new kg9(pl4Var);
    }
}
