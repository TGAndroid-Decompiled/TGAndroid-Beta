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
public final class aia extends qa9 {
    public int H;
    public zha I;
    public int K;
    public final dia L;
    public final Context c;
    public final yha e;
    public xha f;
    public xha h;
    public String n;
    public int r;
    public int s;
    public int w;
    public ArrayList d = new ArrayList();
    public int x = -1;
    public int y = -1;
    public int E = -1;
    public int F = -1;
    public int G = -1;
    public boolean J = false;

    public aia(dia diaVar, Context context) {
        this.L = diaVar;
        this.c = context;
        ?? jz9Var = new jz9(false);
        this.e = jz9Var;
        jz9Var.a = new eb9(this, (byte) 10);
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
        xha xhaVar = this.h;
        if (xhaVar != null) {
            hl.r(xhaVar);
            this.h = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, true, true, true, 0L, false, 0, 0);
        f();
        this.L.E0(true);
        if (TextUtils.isEmpty(str)) {
            this.L.I0();
            this.r = -1;
            this.J = false;
        } else {
            this.J = true;
            int i = this.r + 1;
            this.r = i;
            this.L.L1.e(true, true);
            gp3 gp3Var = Utilities.g;
            xha xhaVar2 = new xha(this, str, i, (byte) 0);
            this.f = xhaVar2;
            gp3Var.d(xhaVar2, 300L);
        }
        this.L.E0(false);
    }

    @Override
    public final int b() {
        this.H = 0;
        this.x = -1;
        this.y = -1;
        this.F = -1;
        this.G = -1;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        int i = this.H;
        if (isEmpty) {
            this.E = i;
            this.H = i + 2;
            this.x = i + 1;
            dia diaVar = this.L;
            if (diaVar.z2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = diaVar.z2.size() + i3;
            }
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.G = i4;
            this.K = i5;
            return i5;
        }
        int i6 = i + 1;
        this.H = i6;
        this.E = i;
        int size = this.e.d.size() + this.d.size() + i6;
        this.H = size;
        if (size == 1) {
            this.E = -1;
            this.H = 0;
            this.K = 0;
            return 0;
        }
        int i7 = size + 1;
        this.H = i7;
        this.G = size;
        this.K = i7;
        return i7;
    }

    @Override
    public final int d(int i) {
        if (i == this.G) {
            return 4;
        }
        if (i == this.E) {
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
    public final void t(ub9 ub9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int z1;
        boolean z;
        boolean z2;
        TLObject tLObject;
        String str3;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        boolean z3;
        boolean z4;
        int z12;
        dia diaVar = this.L;
        ik6 ik6Var = diaVar.P1;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((ra9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        yha yhaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((em3) diaVar.z2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = wv2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User X1 = ef7.s1(diaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = wv2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = yhaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (z12 = hl.z1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new kp4(xrb.q6, diaVar.J0), z12, str4.length() + z12, 33);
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
            if (view instanceof qy8) {
                qy8 qy8Var = (qy8) view;
                qy8Var.z(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                qy8Var.N = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof gia) {
                gia giaVar = (gia) view;
                if (ik6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                giaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            sha shaVar = (sha) arrayList.get(i4);
            j2 = shaVar.a.id;
            str2 = shaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) yhaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = wv2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = yhaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (z1 = hl.z1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new kp4(xrb.q6, diaVar.J0), z1, str6.length() + z1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof qy8) {
            qy8 qy8Var2 = (qy8) view;
            qy8Var2.z(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            qy8Var2.N = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof gia) {
            gia giaVar2 = (gia) view;
            if (ik6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            giaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        p75 p75Var;
        nsb nsbVar;
        float f;
        dia diaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (diaVar.c2 && diaVar.j2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new gb9(-1, hl.M(f)));
                            p75Var = view;
                        } else {
                            View giaVar = new gia(0, diaVar.J0, context);
                            giaVar.setLayoutParams(new gb9(-1, hl.M(100.0f)));
                            p75Var = giaVar;
                        }
                    } else {
                        nsbVar = new eu8((byte) 6, context, this);
                    }
                } else {
                    p75 p75Var2 = new p75(context, diaVar.J0);
                    p75Var2.setTextColor(xrb.f7);
                    vsb.h(xrb.e7, diaVar.J0, p75Var2);
                    p75Var2.setText(xd6.M0(2131746089, null));
                    p75Var = p75Var2;
                }
            } else {
                nsb nsbVar2 = new nsb(context, diaVar.J0, (byte) 11);
                nsbVar2.setItemAnimator(null);
                nsbVar2.setLayoutAnimation(null);
                zr zrVar = new zr((byte) 17);
                zrVar.i1(0);
                nsbVar2.setLayoutManager(zrVar);
                zha zhaVar = new zha(this, context, diaVar.a, diaVar.J0);
                this.I = zhaVar;
                nsbVar2.setAdapter(zhaVar);
                nsbVar2.setOnItemClickListener(new h79(this, (byte) 8));
                nsbVar = nsbVar2;
            }
            p75Var = nsbVar;
        } else {
            qy8 qy8Var = new qy8(context, diaVar.J0);
            qy8Var.G0 = true;
            qy8Var.n0 = true;
            p75Var = qy8Var;
        }
        return new ub9(p75Var);
    }
}
