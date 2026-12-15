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
public final class ora extends fg9 {
    public final Context c;
    public dra e;
    public int n;
    public final byte r;
    public int s;
    public final tsa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public ora(tsa tsaVar, Context context, int i) {
        this.w = tsaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final db7 E(int i) {
        if (i < this.d.size()) {
            return (db7) this.d.get(i);
        }
        return (db7) this.f.get(i - this.d.size());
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
                this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new bg7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        dra draVar = this.e;
        if (draVar != null) {
            bm.r(draVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        tsa tsaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    tsaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            nra[] nraVarArr = tsaVar.n0;
            if (i < nraVarArr.length) {
                nra nraVar = nraVarArr[i];
                if (nraVar.F == this.r) {
                    nraVar.w.e(true, z);
                }
                i++;
            } else {
                dra draVar2 = new dra(this, str, (byte) 1);
                this.e = draVar2;
                bm.g3(draVar2, 300L);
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
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = hh9Var.a;
        tsa tsaVar = this.w;
        long j = tsaVar.m1;
        SparseArray[] sparseArrayArr = tsaVar.c1;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof loa) {
                loa loaVar = (loa) view;
                db7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                loaVar.c(E, z3);
                if (tsaVar.F1) {
                    if (db7.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.f1()) >= 0) {
                        z4 = true;
                    }
                    loaVar.b(z4, !tsaVar.e1);
                    return;
                }
                loaVar.b(false, !tsaVar.e1);
            }
        } else if (b == 3) {
            if (view instanceof ooa) {
                ooa ooaVar = (ooa) view;
                db7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ooaVar.E = z2;
                ooaVar.e();
                ooaVar.c0 = E2;
                ooaVar.requestLayout();
                if (tsaVar.F1) {
                    if (db7.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.f1()) >= 0) {
                        z4 = true;
                    }
                    ooaVar.f(z4, !tsaVar.e1);
                    return;
                }
                ooaVar.f(false, !tsaVar.e1);
            }
        } else if (b == 4 && (view instanceof hoa)) {
            hoa hoaVar = (hoa) view;
            db7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            hoaVar.f(E3, z);
            if (tsaVar.F1) {
                if (db7.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.f1()) >= 0) {
                    z4 = true;
                }
                hoaVar.e(z4, !tsaVar.e1);
                return;
            }
            hoaVar.e(false, !tsaVar.e1);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout tk4Var;
        tsa tsaVar = this.w;
        cyb cybVar = tsaVar.I1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            tk4Var = new loa(0, cybVar, context);
        } else if (b == 4) {
            tk4Var = new tk4(this, context, cybVar, (byte) 1);
        } else {
            ooa ooaVar = new ooa(0, cybVar, context);
            ooaVar.setDelegate(tsaVar.Y1);
            tk4Var = ooaVar;
        }
        tk4Var.setLayoutParams(new tg9(-1, -2));
        return new hh9(tk4Var);
    }
}
