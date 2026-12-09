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
public final class gqa extends gf9 {
    public final Context c;
    public fqa e;
    public int n;
    public final byte r;
    public int s;
    public final kra w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public gqa(kra kraVar, Context context, int i) {
        this.w = kraVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final pa7 E(int i) {
        if (i < this.d.size()) {
            return (pa7) this.d.get(i);
        }
        return (pa7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (!gi3.B(j)) {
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
                this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new kf7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        fqa fqaVar = this.e;
        if (fqaVar != null) {
            bm.r(fqaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        kra kraVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    kraVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = kraVar.n0;
            if (i < eqaVarArr.length) {
                eqa eqaVar = eqaVarArr[i];
                if (eqaVar.F == this.r) {
                    eqaVar.w.e(true, z);
                }
                i++;
            } else {
                fqa fqaVar2 = new fqa(this, str, (byte) 0);
                this.e = fqaVar2;
                bm.g3(fqaVar2, 300L);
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
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = ig9Var.a;
        kra kraVar = this.w;
        long j = kraVar.m1;
        SparseArray[] sparseArrayArr = kraVar.c1;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof dna) {
                dna dnaVar = (dna) view;
                pa7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                dnaVar.c(E, z3);
                if (kraVar.F1) {
                    if (pa7.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.f1()) >= 0) {
                        z4 = true;
                    }
                    dnaVar.b(z4, !kraVar.e1);
                    return;
                }
                dnaVar.b(false, !kraVar.e1);
            }
        } else if (b == 3) {
            if (view instanceof gna) {
                gna gnaVar = (gna) view;
                pa7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gnaVar.E = z2;
                gnaVar.e();
                gnaVar.c0 = E2;
                gnaVar.requestLayout();
                if (kraVar.F1) {
                    if (pa7.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.f1()) >= 0) {
                        z4 = true;
                    }
                    gnaVar.f(z4, !kraVar.e1);
                    return;
                }
                gnaVar.f(false, !kraVar.e1);
            }
        } else if (b == 4 && (view instanceof yma)) {
            yma ymaVar = (yma) view;
            pa7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ymaVar.f(E3, z);
            if (kraVar.F1) {
                if (pa7.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.f1()) >= 0) {
                    z4 = true;
                }
                ymaVar.e(z4, !kraVar.e1);
                return;
            }
            ymaVar.e(false, !kraVar.e1);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout ek4Var;
        kra kraVar = this.w;
        iwb iwbVar = kraVar.I1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            ek4Var = new dna(0, iwbVar, context);
        } else if (b == 4) {
            ek4Var = new ek4(this, context, iwbVar, (byte) 1);
        } else {
            gna gnaVar = new gna(0, iwbVar, context);
            gnaVar.setDelegate(kraVar.Y1);
            ek4Var = gnaVar;
        }
        ek4Var.setLayoutParams(new uf9(-1, -2));
        return new ig9(ek4Var);
    }
}
