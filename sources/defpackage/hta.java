package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.ui.ActionBar.e;
public final class hta extends ai9 {
    public final Context c;
    public qma e;
    public int n;
    public final byte r;
    public int s;
    public final kua w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public hta(kua kuaVar, Context context, int i) {
        this.w = kuaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final fc7 E(int i) {
        if (i < this.d.size()) {
            return (fc7) this.d.get(i);
        }
        return (fc7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.h1;
        if (!qi3.B(j)) {
            if (this.h != 0) {
                eVar.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
            }
            if (str != null && str.length() != 0) {
                TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                tLMethod_messages_search.limit = 50;
                tLMethod_messages_search.offset_id = i;
                byte b = this.r;
                if (b == 1) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
                } else if (b == 3) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
                } else if (b == 4) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
                }
                tLMethod_messages_search.q = str;
                tLMethod_messages_search.peer = eVar.getMessagesController().l1(j);
                if (j2 != 0) {
                    int i2 = (j > eVar.getUserConfig().e() ? 1 : (j == eVar.getUserConfig().e() ? 0 : -1));
                    int i3 = tLMethod_messages_search.flags;
                    if (i2 == 0) {
                        tLMethod_messages_search.flags = i3 | 4;
                        tLMethod_messages_search.saved_peer_id = eVar.getMessagesController().l1(j2);
                    } else {
                        tLMethod_messages_search.flags = i3 | 2;
                        tLMethod_messages_search.top_msg_id = (int) j2;
                    }
                }
                if (tLMethod_messages_search.peer == null) {
                    return;
                }
                int i4 = this.n + 1;
                this.n = i4;
                this.s++;
                this.h = eVar.getConnectionsManager().sendRequest(tLMethod_messages_search, new fh7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        qma qmaVar = this.e;
        if (qmaVar != null) {
            bm.r(qmaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        kua kuaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    kuaVar.h1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            gta[] gtaVarArr = kuaVar.V;
            if (i < gtaVarArr.length) {
                gta gtaVar = gtaVarArr[i];
                if (gtaVar.y == this.r) {
                    gtaVar.r.e(true, z);
                }
                i++;
            } else {
                qma qmaVar2 = new qma(this, str, (byte) 6);
                this.e = qmaVar2;
                bm.h3(qmaVar2, 300L);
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
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = cj9Var.a;
        kua kuaVar = this.w;
        long j = kuaVar.Z0;
        SparseArray[] sparseArrayArr = kuaVar.P0;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof jqa) {
                jqa jqaVar = (jqa) view;
                fc7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                jqaVar.c(E, z3);
                if (kuaVar.o1) {
                    if (fc7.E0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.i1()) >= 0) {
                        z4 = true;
                    }
                    jqaVar.b(z4, !kuaVar.R0);
                    return;
                }
                jqaVar.b(false, !kuaVar.R0);
            }
        } else if (b == 3) {
            if (view instanceof mqa) {
                mqa mqaVar = (mqa) view;
                fc7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mqaVar.E = z2;
                mqaVar.e();
                mqaVar.c0 = E2;
                mqaVar.requestLayout();
                if (kuaVar.o1) {
                    if (fc7.E0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.i1()) >= 0) {
                        z4 = true;
                    }
                    mqaVar.f(z4, !kuaVar.R0);
                    return;
                }
                mqaVar.f(false, !kuaVar.R0);
            }
        } else if (b == 4 && (view instanceof fqa)) {
            fqa fqaVar = (fqa) view;
            fc7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            fqaVar.f(E3, z);
            if (kuaVar.o1) {
                if (fc7.E0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.i1()) >= 0) {
                    z4 = true;
                }
                fqaVar.e(z4, !kuaVar.R0);
                return;
            }
            fqaVar.e(false, !kuaVar.R0);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout pk4Var;
        kua kuaVar = this.w;
        k0c k0cVar = kuaVar.r1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            pk4Var = new jqa(0, k0cVar, context);
        } else if (b == 4) {
            pk4Var = new pk4(this, context, k0cVar, (byte) 1);
        } else {
            mqa mqaVar = new mqa(0, k0cVar, context);
            mqaVar.setDelegate(kuaVar.G1);
            pk4Var = mqaVar;
        }
        pk4Var.setLayoutParams(new oi9(-1, -2));
        return new cj9(pk4Var);
    }
}
