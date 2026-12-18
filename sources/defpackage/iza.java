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
public final class iza extends an9 {
    public final Context c;
    public gka e;
    public int n;
    public final byte r;
    public int s;
    public final m0b w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public iza(m0b m0bVar, Context context, int i) {
        this.w = m0bVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final ug7 E(int i) {
        if (i < this.d.size()) {
            return (ug7) this.d.get(i);
        }
        return (ug7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.i1;
        if (!gl3.B(j)) {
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
                this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new ql7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        gka gkaVar = this.e;
        if (gkaVar != null) {
            cm.r(gkaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        m0b m0bVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    m0bVar.i1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            hza[] hzaVarArr = m0bVar.b0;
            if (i < hzaVarArr.length) {
                hza hzaVar = hzaVarArr[i];
                if (hzaVar.y == this.r) {
                    hzaVar.r.e(true, z);
                }
                i++;
            } else {
                gka gkaVar2 = new gka(this, str, (byte) 15);
                this.e = gkaVar2;
                cm.g3(gkaVar2, 300L);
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
    public final void t(co9 co9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = co9Var.a;
        m0b m0bVar = this.w;
        long j = m0bVar.a1;
        SparseArray[] sparseArrayArr = m0bVar.Q0;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof jwa) {
                jwa jwaVar = (jwa) view;
                ug7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                jwaVar.c(E, z3);
                if (m0bVar.p1) {
                    if (ug7.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.f1()) >= 0) {
                        z4 = true;
                    }
                    jwaVar.b(z4, !m0bVar.S0);
                    return;
                }
                jwaVar.b(false, !m0bVar.S0);
            }
        } else if (b == 3) {
            if (view instanceof mwa) {
                mwa mwaVar = (mwa) view;
                ug7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mwaVar.H = z2;
                mwaVar.e();
                mwaVar.f0 = E2;
                mwaVar.requestLayout();
                if (m0bVar.p1) {
                    if (ug7.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.f1()) >= 0) {
                        z4 = true;
                    }
                    mwaVar.f(z4, !m0bVar.S0);
                    return;
                }
                mwaVar.f(false, !m0bVar.S0);
            }
        } else if (b == 4 && (view instanceof fwa)) {
            fwa fwaVar = (fwa) view;
            ug7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            fwaVar.f(E3, z);
            if (m0bVar.p1) {
                if (ug7.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.f1()) >= 0) {
                    z4 = true;
                }
                fwaVar.e(z4, !m0bVar.S0);
                return;
            }
            fwaVar.e(false, !m0bVar.S0);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout jo4Var;
        m0b m0bVar = this.w;
        f6c f6cVar = m0bVar.s1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            jo4Var = new jwa(0, f6cVar, context);
        } else if (b == 4) {
            jo4Var = new jo4(this, context, f6cVar, (byte) 1);
        } else {
            mwa mwaVar = new mwa(0, f6cVar, context);
            mwaVar.setDelegate(m0bVar.H1);
            jo4Var = mwaVar;
        }
        jo4Var.setLayoutParams(new on9(-1, -2));
        return new co9(jo4Var);
    }
}
