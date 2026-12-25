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
public final class gwa extends tn9 {
    public int K;
    public fwa L;
    public int N;
    public final jwa O;
    public final Context c;
    public final ewa e;
    public dwa f;
    public dwa h;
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

    public gwa(jwa jwaVar, Context context) {
        this.O = jwaVar;
        this.c = context;
        ?? wcaVar = new wca(false);
        this.e = wcaVar;
        wcaVar.a = new ef9(this, (byte) 13);
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        dwa dwaVar = this.h;
        if (dwaVar != null) {
            cn.r(dwaVar);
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
            nv3 nv3Var = Utilities.g;
            dwa dwaVar2 = new dwa(this, str, i, (byte) 0);
            this.f = dwaVar2;
            nv3Var.c(dwaVar2, 300L);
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
            jwa jwaVar = this.O;
            if (jwaVar.y2.size() > 0) {
                int i2 = this.K;
                int i3 = i2 + 1;
                this.K = i3;
                this.y = i2;
                this.I = i3;
                this.K = jwaVar.y2.size() + i3;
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
    public final void t(vo9 vo9Var, int i) {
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
        jwa jwaVar = this.O;
        jv6 jv6Var = jwaVar.O1;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((un9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ewa ewaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.I;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((bs3) jwaVar.y2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = h03.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User b2 = cq7.w1(jwaVar.a).b2(Long.valueOf(tL_encryptedChat2.user_id));
                        if (b2 != null) {
                            j3 = b2.id;
                            m = h03.m(0, b2.first_name, b2.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = ewaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (C12 = cn.C1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new dx4(d7c.k6, jwaVar.K0), C12, str4.length() + C12, 33);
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
            if (view instanceof ub9) {
                ub9 ub9Var = (ub9) view;
                ub9Var.v(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ub9Var.P = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof mwa) {
                mwa mwaVar = (mwa) view;
                if (jv6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                mwaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            yva yvaVar = (yva) arrayList.get(i4);
            j2 = yvaVar.a.id;
            str2 = yvaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) ewaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = h03.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = ewaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (C1 = cn.C1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new dx4(d7c.k6, jwaVar.K0), C1, str6.length() + C1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof ub9) {
            ub9 ub9Var2 = (ub9) view;
            ub9Var2.v(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            ub9Var2.P = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof mwa) {
            mwa mwaVar2 = (mwa) view;
            if (jv6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            mwaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        rh5 rh5Var;
        t7c t7cVar;
        float f;
        jwa jwaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (jwaVar.b2 && jwaVar.i2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new ho9(-1, cn.M(f)));
                            rh5Var = view;
                        } else {
                            View mwaVar = new mwa(0, jwaVar.K0, context);
                            mwaVar.setLayoutParams(new ho9(-1, cn.M(100.0f)));
                            rh5Var = mwaVar;
                        }
                    } else {
                        t7cVar = new a79((byte) 7, context, this);
                    }
                } else {
                    rh5 rh5Var2 = new rh5(context, jwaVar.K0);
                    rh5Var2.setTextColor(d7c.Z6);
                    f8c.h(d7c.Y6, jwaVar.K0, rh5Var2);
                    rh5Var2.setText(uo6.M0(2131745934, null));
                    rh5Var = rh5Var2;
                }
            } else {
                t7c t7cVar2 = new t7c(context, jwaVar.K0, (byte) 11);
                t7cVar2.setItemAnimator(null);
                t7cVar2.setLayoutAnimation(null);
                au auVar = new au((byte) 17);
                auVar.i1(0);
                t7cVar2.setLayoutManager(auVar);
                fwa fwaVar = new fwa(this, context, jwaVar.a, jwaVar.K0);
                this.L = fwaVar;
                t7cVar2.setAdapter(fwaVar);
                t7cVar2.setOnItemClickListener(new nf9(this, (byte) 10));
                t7cVar = t7cVar2;
            }
            rh5Var = t7cVar;
        } else {
            ub9 ub9Var = new ub9(context, jwaVar.K0);
            ub9Var.I0 = true;
            ub9Var.p0 = true;
            rh5Var = ub9Var;
        }
        return new vo9(rh5Var);
    }
}
