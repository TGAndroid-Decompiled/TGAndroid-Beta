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
public final class dma extends xe9 {
    public int H;
    public cma I;
    public int K;
    public final gma L;
    public final Context c;
    public final bma e;
    public zla f;
    public zla h;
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

    public dma(gma gmaVar, Context context) {
        this.L = gmaVar;
        this.c = context;
        ?? g3aVar = new g3a(false);
        this.e = g3aVar;
        g3aVar.a = new tf8(this, (byte) 20);
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        zla zlaVar = this.h;
        if (zlaVar != null) {
            am.r(zlaVar);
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
            cr3 cr3Var = Utilities.g;
            zla zlaVar2 = new zla(this, str, i, (byte) 0);
            this.f = zlaVar2;
            cr3Var.c(zlaVar2, 300L);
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
            gma gmaVar = this.L;
            if (gmaVar.v2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = gmaVar.v2.size() + i3;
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
    public final void t(zf9 zf9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int B1;
        boolean z;
        boolean z2;
        TLObject tLObject;
        String str3;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        boolean z3;
        boolean z4;
        int B12;
        gma gmaVar = this.L;
        vn6 vn6Var = gmaVar.L1;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((ye9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        bma bmaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((xn3) gmaVar.v2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = px2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User X1 = li7.s1(gmaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = px2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = bmaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (B12 = am.B1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new pr4(jwb.q6, gmaVar.H0), B12, str4.length() + B12, 33);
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
            if (view instanceof b39) {
                b39 b39Var = (b39) view;
                b39Var.x(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                b39Var.M = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof jma) {
                jma jmaVar = (jma) view;
                if (vn6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                jmaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            ula ulaVar = (ula) arrayList.get(i4);
            j2 = ulaVar.a.id;
            str2 = ulaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) bmaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = px2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = bmaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (B1 = am.B1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new pr4(jwb.q6, gmaVar.H0), B1, str6.length() + B1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof b39) {
            b39 b39Var2 = (b39) view;
            b39Var2.x(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            b39Var2.M = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof jma) {
            jma jmaVar2 = (jma) view;
            if (vn6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            jmaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ab5 ab5Var;
        zwb zwbVar;
        float f;
        gma gmaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (gmaVar.Y1 && gmaVar.f2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new lf9(-1, am.M(f)));
                            ab5Var = view;
                        } else {
                            View jmaVar = new jma(0, gmaVar.H0, context);
                            jmaVar.setLayoutParams(new lf9(-1, am.M(100.0f)));
                            ab5Var = jmaVar;
                        }
                    } else {
                        zwbVar = new ly8((byte) 7, context, this);
                    }
                } else {
                    ab5 ab5Var2 = new ab5(context, gmaVar.H0);
                    ab5Var2.setTextColor(jwb.f7);
                    hxb.h(jwb.e7, gmaVar.H0, ab5Var2);
                    ab5Var2.setText(jh6.M0(2131746028, null));
                    ab5Var = ab5Var2;
                }
            } else {
                zwb zwbVar2 = new zwb(context, gmaVar.H0, (byte) 11);
                zwbVar2.setItemAnimator(null);
                zwbVar2.setLayoutAnimation(null);
                xs xsVar = new xs((byte) 17);
                xsVar.i1(0);
                zwbVar2.setLayoutManager(xsVar);
                cma cmaVar = new cma(this, context, gmaVar.a, gmaVar.H0);
                this.I = cmaVar;
                zwbVar2.setAdapter(cmaVar);
                zwbVar2.setOnItemClickListener(new cb9(this, (byte) 9));
                zwbVar = zwbVar2;
            }
            ab5Var = zwbVar;
        } else {
            b39 b39Var = new b39(context, gmaVar.H0);
            b39Var.F0 = true;
            b39Var.m0 = true;
            ab5Var = b39Var;
        }
        return new zf9(ab5Var);
    }
}
