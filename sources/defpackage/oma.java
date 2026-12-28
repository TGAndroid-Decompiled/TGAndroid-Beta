package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oma extends jf9 {
    public int K;
    public nma L;
    public int N;
    public final rma O;
    public final Context c;
    public final mma e;
    public lma f;
    public lma h;
    public String n;
    public int r;
    public int s;
    public int w;
    public ArrayList d = new ArrayList();
    public int x = -1;
    public int y = -1;
    public int H = -1;
    public int I = -1;
    public int J = -1;
    public boolean M = false;

    public oma(rma rmaVar, Context context) {
        this.O = rmaVar;
        this.c = context;
        ?? v3aVar = new v3a(false);
        this.e = v3aVar;
        v3aVar.a = new f98(this, (byte) 23);
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 1 && i != 4) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = str;
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        lma lmaVar = this.h;
        if (lmaVar != null) {
            nm.r(lmaVar);
            this.h = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, true, true, true, 0L, false, 0, 0);
        f();
        this.O.z0(true);
        if (TextUtils.isEmpty(str)) {
            this.O.D0();
            this.r = -1;
            this.M = false;
        } else {
            this.M = true;
            int i = this.r + 1;
            this.r = i;
            this.O.K1.e(true, true);
            is3 is3Var = Utilities.g;
            lma lmaVar2 = new lma(this, str, i, (byte) 0);
            this.f = lmaVar2;
            is3Var.c(lmaVar2, 300L);
        }
        this.O.z0(false);
    }

    @Override
    public final int b() {
        this.K = 0;
        this.x = -1;
        this.y = -1;
        this.I = -1;
        this.J = -1;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        int i = this.K;
        if (isEmpty) {
            this.H = i;
            this.K = i + 2;
            this.x = i + 1;
            rma rmaVar = this.O;
            if (rmaVar.y2.size() > 0) {
                int i2 = this.K;
                int i3 = i2 + 1;
                this.K = i3;
                this.y = i2;
                this.I = i3;
                this.K = rmaVar.y2.size() + i3;
            }
            int i4 = this.K;
            int i5 = i4 + 1;
            this.K = i5;
            this.J = i4;
            this.N = i5;
            return i5;
        }
        int i6 = i + 1;
        this.K = i6;
        this.H = i;
        int size = this.e.d.size() + this.d.size() + i6;
        this.K = size;
        if (size == 1) {
            this.H = -1;
            this.K = 0;
            this.N = 0;
            return 0;
        }
        int i7 = size + 1;
        this.K = i7;
        this.J = size;
        this.N = i7;
        return i7;
    }

    @Override
    public final int d(int i) {
        if (i == this.J) {
            return 4;
        }
        if (i == this.H) {
            return 1;
        }
        if (i == this.x) {
            return 2;
        }
        if (i == this.y) {
            return 3;
        }
        if (TextUtils.isEmpty(this.n)) {
            return 0;
        }
        return 5;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int C1;
        boolean z;
        boolean z2;
        TLObject tLObject;
        String str3;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        boolean z3;
        boolean z4;
        int C12;
        rma rmaVar = this.O;
        xo6 xo6Var = rmaVar.O1;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((kf9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        mma mmaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.I;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((wo3) rmaVar.y2.get(i - i3)).a;
                if (tLObject3 instanceof qzc) {
                    qzc qzcVar = (qzc) tLObject3;
                    j3 = qzcVar.id;
                    m = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                } else if (tLObject3 instanceof tub) {
                    tub tubVar = (tub) tLObject3;
                    j3 = -tubVar.id;
                    m = tubVar.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        qzc b2 = gj7.w1(rmaVar.a).b2(Long.valueOf(tL_encryptedChat2.user_id));
                        if (b2 != null) {
                            j3 = b2.id;
                            m = hx2.m(0, b2.first_name, b2.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = mmaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (C12 = nm.C1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new at4(aje.k6, rmaVar.K0), C12, str4.length() + C12, 33);
                    tLObject = tLObject3;
                    str3 = spannableStringBuilder;
                } else {
                    tLObject = tLObject3;
                    str3 = m;
                }
                tL_encryptedChat = tL_encryptedChat2;
            } else {
                tLObject = null;
                str3 = null;
                tL_encryptedChat = null;
                j3 = 0;
            }
            if (view instanceof t39) {
                t39 t39Var = (t39) view;
                t39Var.w(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                t39Var.P = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof uma) {
                uma umaVar = (uma) view;
                if (xo6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                umaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            gma gmaVar = (gma) arrayList.get(i4);
            j2 = gmaVar.a.id;
            str2 = gmaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) mmaVar.d.get(i4);
            if (tLObject2 instanceof qzc) {
                qzc qzcVar2 = (qzc) tLObject2;
                j = qzcVar2.id;
                str = hx2.m(0, qzcVar2.first_name, qzcVar2.last_name);
            } else {
                tub tubVar2 = (tub) tLObject2;
                j = -tubVar2.id;
                str = tubVar2.title;
            }
            String str6 = mmaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (C1 = nm.C1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new at4(aje.k6, rmaVar.K0), C1, str6.length() + C1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof t39) {
            t39 t39Var2 = (t39) view;
            t39Var2.w(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            t39Var2.P = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof uma) {
            uma umaVar2 = (uma) view;
            if (xo6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            umaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        id5 id5Var;
        qje qjeVar;
        float f;
        rma rmaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (rmaVar.b2 && rmaVar.i2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new wf9(-1, nm.M(f)));
                            id5Var = view;
                        } else {
                            View umaVar = new uma(0, rmaVar.K0, context);
                            umaVar.setLayoutParams(new wf9(-1, nm.M(100.0f)));
                            id5Var = umaVar;
                        }
                    } else {
                        qjeVar = new cu8((byte) 8, context, this);
                    }
                } else {
                    id5 id5Var2 = new id5(context, rmaVar.K0);
                    id5Var2.setTextColor(aje.Z6);
                    cke.h(aje.Y6, rmaVar.K0, id5Var2);
                    id5Var2.setText(ki6.M0(2131745934, null));
                    id5Var = id5Var2;
                }
            } else {
                qje qjeVar2 = new qje(context, rmaVar.K0, (byte) 11);
                qjeVar2.setItemAnimator(null);
                qjeVar2.setLayoutAnimation(null);
                lt ltVar = new lt((byte) 17);
                ltVar.i1(0);
                qjeVar2.setLayoutManager(ltVar);
                nma nmaVar = new nma(this, context, rmaVar.a, rmaVar.K0);
                this.L = nmaVar;
                qjeVar2.setAdapter(nmaVar);
                qjeVar2.setOnItemClickListener(new i79(this, (byte) 10));
                qjeVar = qjeVar2;
            }
            id5Var = qjeVar;
        } else {
            t39 t39Var = new t39(context, rmaVar.K0);
            t39Var.I0 = true;
            t39Var.p0 = true;
            id5Var = t39Var;
        }
        return new kg9(id5Var);
    }
}
