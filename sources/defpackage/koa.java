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
public final class koa extends bh9 {
    public int K;
    public joa L;
    public int N;
    public final noa O;
    public final Context c;
    public final ioa e;
    public hoa f;
    public hoa h;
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

    public koa(noa noaVar, Context context) {
        this.O = noaVar;
        this.c = context;
        ?? q5aVar = new q5a(false);
        this.e = q5aVar;
        q5aVar.a = new xa8(this, (byte) 23);
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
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
        hoa hoaVar = this.h;
        if (hoaVar != null) {
            nm.r(hoaVar);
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
            js3 js3Var = Utilities.g;
            hoa hoaVar2 = new hoa(this, str, i, (byte) 0);
            this.f = hoaVar2;
            js3Var.c(hoaVar2, 300L);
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
            noa noaVar = this.O;
            if (noaVar.y2.size() > 0) {
                int i2 = this.K;
                int i3 = i2 + 1;
                this.K = i3;
                this.y = i2;
                this.I = i3;
                this.K = noaVar.y2.size() + i3;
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
    public final void t(ci9 ci9Var, int i) {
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
        noa noaVar = this.O;
        sp6 sp6Var = noaVar.O1;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((ch9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ioa ioaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.I;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((xo3) noaVar.y2.get(i - i3)).a;
                if (tLObject3 instanceof k2d) {
                    k2d k2dVar = (k2d) tLObject3;
                    j3 = k2dVar.id;
                    m = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                } else if (tLObject3 instanceof bxb) {
                    bxb bxbVar = (bxb) tLObject3;
                    j3 = -bxbVar.id;
                    m = bxbVar.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        k2d b2 = mk7.w1(noaVar.a).b2(Long.valueOf(tL_encryptedChat2.user_id));
                        if (b2 != null) {
                            j3 = b2.id;
                            m = jx2.m(0, b2.first_name, b2.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = ioaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (C12 = nm.C1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new bt4(yle.k6, noaVar.K0), C12, str4.length() + C12, 33);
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
            if (view instanceof l59) {
                l59 l59Var = (l59) view;
                l59Var.w(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                l59Var.P = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof qoa) {
                qoa qoaVar = (qoa) view;
                if (sp6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                qoaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            coa coaVar = (coa) arrayList.get(i4);
            j2 = coaVar.a.id;
            str2 = coaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) ioaVar.d.get(i4);
            if (tLObject2 instanceof k2d) {
                k2d k2dVar2 = (k2d) tLObject2;
                j = k2dVar2.id;
                str = jx2.m(0, k2dVar2.first_name, k2dVar2.last_name);
            } else {
                bxb bxbVar2 = (bxb) tLObject2;
                j = -bxbVar2.id;
                str = bxbVar2.title;
            }
            String str6 = ioaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (C1 = nm.C1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new bt4(yle.k6, noaVar.K0), C1, str6.length() + C1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof l59) {
            l59 l59Var2 = (l59) view;
            l59Var2.w(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            l59Var2.P = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof qoa) {
            qoa qoaVar2 = (qoa) view;
            if (sp6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            qoaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        kd5 kd5Var;
        ome omeVar;
        float f;
        noa noaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (noaVar.b2 && noaVar.i2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new oh9(-1, nm.M(f)));
                            kd5Var = view;
                        } else {
                            View qoaVar = new qoa(0, noaVar.K0, context);
                            qoaVar.setLayoutParams(new oh9(-1, nm.M(100.0f)));
                            kd5Var = qoaVar;
                        }
                    } else {
                        omeVar = new vv8((byte) 8, context, this);
                    }
                } else {
                    kd5 kd5Var2 = new kd5(context, noaVar.K0);
                    kd5Var2.setTextColor(yle.Z6);
                    ane.h(yle.Y6, noaVar.K0, kd5Var2);
                    kd5Var2.setText(fj6.M0(2131745901, null));
                    kd5Var = kd5Var2;
                }
            } else {
                ome omeVar2 = new ome(context, noaVar.K0, (byte) 11);
                omeVar2.setItemAnimator(null);
                omeVar2.setLayoutAnimation(null);
                lt ltVar = new lt((byte) 17);
                ltVar.i1(0);
                omeVar2.setLayoutManager(ltVar);
                joa joaVar = new joa(this, context, noaVar.a, noaVar.K0);
                this.L = joaVar;
                omeVar2.setAdapter(joaVar);
                omeVar2.setOnItemClickListener(new c99(this, (byte) 10));
                omeVar = omeVar2;
            }
            kd5Var = omeVar;
        } else {
            l59 l59Var = new l59(context, noaVar.K0);
            l59Var.I0 = true;
            l59Var.p0 = true;
            kd5Var = l59Var;
        }
        return new ci9(kd5Var);
    }
}
