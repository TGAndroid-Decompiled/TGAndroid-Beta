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
public final class cja extends pb9 {
    public int H;
    public bja I;
    public int K;
    public final fja L;
    public final Context c;
    public final aja e;
    public zia f;
    public zia h;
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

    public cja(fja fjaVar, Context context) {
        this.L = fjaVar;
        this.c = context;
        ?? i0aVar = new i0a(false);
        this.e = i0aVar;
        i0aVar.a = new xb9(this, (byte) 11);
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
        zia ziaVar = this.h;
        if (ziaVar != null) {
            gl.r(ziaVar);
            this.h = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, true, true, true, 0L, false, 0, 0);
        f();
        this.L.y0(true);
        if (TextUtils.isEmpty(str)) {
            this.L.C0();
            this.r = -1;
            this.J = false;
        } else {
            this.J = true;
            int i = this.r + 1;
            this.r = i;
            this.L.H1.e(true, true);
            zp3 zp3Var = Utilities.g;
            zia ziaVar2 = new zia(this, str, i, (byte) 0);
            this.f = ziaVar2;
            zp3Var.d(ziaVar2, 300L);
        }
        this.L.y0(false);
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
            fja fjaVar = this.L;
            if (fjaVar.v2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = fjaVar.v2.size() + i3;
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
    public final void t(vc9 vc9Var, int i) {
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
        fja fjaVar = this.L;
        fl6 fl6Var = fjaVar.L1;
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((qb9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        aja ajaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((wm3) fjaVar.v2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = pw2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User X1 = fg7.s1(fjaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = pw2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = ajaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (z12 = gl.z1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new gq4(zsb.q6, fjaVar.H0), z12, str4.length() + z12, 33);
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
            if (view instanceof qz8) {
                qz8 qz8Var = (qz8) view;
                qz8Var.y(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                qz8Var.N = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof ija) {
                ija ijaVar = (ija) view;
                if (fl6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ijaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            uia uiaVar = (uia) arrayList.get(i4);
            j2 = uiaVar.a.id;
            str2 = uiaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) ajaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = pw2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = ajaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (z1 = gl.z1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new gq4(zsb.q6, fjaVar.H0), z1, str6.length() + z1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof qz8) {
            qz8 qz8Var2 = (qz8) view;
            qz8Var2.y(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            qz8Var2.N = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof ija) {
            ija ijaVar2 = (ija) view;
            if (fl6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            ijaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        m85 m85Var;
        ptb ptbVar;
        float f;
        fja fjaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (fjaVar.Y1 && fjaVar.f2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new hc9(-1, gl.M(f)));
                            m85Var = view;
                        } else {
                            View ijaVar = new ija(0, fjaVar.H0, context);
                            ijaVar.setLayoutParams(new hc9(-1, gl.M(100.0f)));
                            m85Var = ijaVar;
                        }
                    } else {
                        ptbVar = new ev8((byte) 6, context, this);
                    }
                } else {
                    m85 m85Var2 = new m85(context, fjaVar.H0);
                    m85Var2.setTextColor(zsb.f7);
                    xtb.h(zsb.e7, fjaVar.H0, m85Var2);
                    m85Var2.setText(ue6.M0(2131746089, null));
                    m85Var = m85Var2;
                }
            } else {
                ptb ptbVar2 = new ptb(context, fjaVar.H0, (byte) 11);
                ptbVar2.setItemAnimator(null);
                ptbVar2.setLayoutAnimation(null);
                yr yrVar = new yr((byte) 17);
                yrVar.i1(0);
                ptbVar2.setLayoutManager(yrVar);
                bja bjaVar = new bja(this, context, fjaVar.a, fjaVar.H0);
                this.I = bjaVar;
                ptbVar2.setAdapter(bjaVar);
                ptbVar2.setOnItemClickListener(new h89(this, (byte) 8));
                ptbVar = ptbVar2;
            }
            m85Var = ptbVar;
        } else {
            qz8 qz8Var = new qz8(context, fjaVar.H0);
            qz8Var.G0 = true;
            qz8Var.n0 = true;
            m85Var = qz8Var;
        }
        return new vc9(m85Var);
    }
}
