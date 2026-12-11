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
public final class aqa extends xe9 {
    public final Context c;
    public zpa e;
    public int n;
    public final byte r;
    public int s;
    public final era w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public aqa(era eraVar, Context context, int i) {
        this.w = eraVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final ca7 E(int i) {
        if (i < this.d.size()) {
            return (ca7) this.d.get(i);
        }
        return (ca7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (!fi3.B(j)) {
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
                this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new ye7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        zpa zpaVar = this.e;
        if (zpaVar != null) {
            am.r(zpaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        era eraVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    eraVar.y1.getConnectionsManager().cancelRequest(this.h, true);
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
            ypa[] ypaVarArr = eraVar.n0;
            if (i < ypaVarArr.length) {
                ypa ypaVar = ypaVarArr[i];
                if (ypaVar.F == this.r) {
                    ypaVar.w.e(true, z);
                }
                i++;
            } else {
                zpa zpaVar2 = new zpa(this, str, (byte) 0);
                this.e = zpaVar2;
                am.g3(zpaVar2, 300L);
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
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = zf9Var.a;
        era eraVar = this.w;
        long j = eraVar.m1;
        SparseArray[] sparseArrayArr = eraVar.c1;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof wma) {
                wma wmaVar = (wma) view;
                ca7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                wmaVar.c(E, z3);
                if (eraVar.F1) {
                    if (ca7.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.f1()) >= 0) {
                        z4 = true;
                    }
                    wmaVar.b(z4, !eraVar.e1);
                    return;
                }
                wmaVar.b(false, !eraVar.e1);
            }
        } else if (b == 3) {
            if (view instanceof zma) {
                zma zmaVar = (zma) view;
                ca7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zmaVar.E = z2;
                zmaVar.e();
                zmaVar.c0 = E2;
                zmaVar.requestLayout();
                if (eraVar.F1) {
                    if (ca7.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.f1()) >= 0) {
                        z4 = true;
                    }
                    zmaVar.f(z4, !eraVar.e1);
                    return;
                }
                zmaVar.f(false, !eraVar.e1);
            }
        } else if (b == 4 && (view instanceof rma)) {
            rma rmaVar = (rma) view;
            ca7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            rmaVar.f(E3, z);
            if (eraVar.F1) {
                if (ca7.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.f1()) >= 0) {
                    z4 = true;
                }
                rmaVar.e(z4, !eraVar.e1);
                return;
            }
            rmaVar.e(false, !eraVar.e1);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout ek4Var;
        era eraVar = this.w;
        ewb ewbVar = eraVar.I1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            ek4Var = new wma(0, ewbVar, context);
        } else if (b == 4) {
            ek4Var = new ek4(this, context, ewbVar, (byte) 1);
        } else {
            zma zmaVar = new zma(0, ewbVar, context);
            zmaVar.setDelegate(eraVar.Y1);
            ek4Var = zmaVar;
        }
        ek4Var.setLayoutParams(new lf9(-1, -2));
        return new zf9(ek4Var);
    }
}
