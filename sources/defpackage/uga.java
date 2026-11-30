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
public final class uga extends k99 {
    public int H;
    public tga I;
    public int K;
    public final xga L;
    public final Context c;
    public final sga e;
    public rga f;
    public rga h;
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

    public uga(xga xgaVar, Context context) {
        this.L = xgaVar;
        this.c = context;
        ?? cy9Var = new cy9(false);
        this.e = cy9Var;
        cy9Var.a = new r29(this, (byte) 12);
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        rga rgaVar = this.h;
        if (rgaVar != null) {
            gl.r(rgaVar);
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
            dp3 dp3Var = Utilities.g;
            rga rgaVar2 = new rga(this, str, i, (byte) 0);
            this.f = rgaVar2;
            dp3Var.d(rgaVar2, 300L);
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
            xga xgaVar = this.L;
            if (xgaVar.z2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = xgaVar.z2.size() + i3;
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
    public final void t(na9 na9Var, int i) {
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
        xga xgaVar = this.L;
        ej6 ej6Var = xgaVar.P1;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((l99) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        sga sgaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((cm3) xgaVar.z2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = uv2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User X1 = ce7.s1(xgaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = uv2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = sgaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (z12 = gl.z1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new fp4(pqb.q6, xgaVar.J0), z12, str4.length() + z12, 33);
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
            if (view instanceof hx8) {
                hx8 hx8Var = (hx8) view;
                hx8Var.C(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                hx8Var.N = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof aha) {
                aha ahaVar = (aha) view;
                if (ej6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ahaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            mga mgaVar = (mga) arrayList.get(i4);
            j2 = mgaVar.a.id;
            str2 = mgaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) sgaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = uv2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = sgaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (z1 = gl.z1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new fp4(pqb.q6, xgaVar.J0), z1, str6.length() + z1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof hx8) {
            hx8 hx8Var2 = (hx8) view;
            hx8Var2.C(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            hx8Var2.N = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof aha) {
            aha ahaVar2 = (aha) view;
            if (ej6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            ahaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        m65 m65Var;
        frb frbVar;
        float f;
        xga xgaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (xgaVar.c2 && xgaVar.j2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new z99(-1, gl.M(f)));
                            m65Var = view;
                        } else {
                            View ahaVar = new aha(0, xgaVar.J0, context);
                            ahaVar.setLayoutParams(new z99(-1, gl.M(100.0f)));
                            m65Var = ahaVar;
                        }
                    } else {
                        frbVar = new vs8((byte) 6, context, this);
                    }
                } else {
                    m65 m65Var2 = new m65(context, xgaVar.J0);
                    m65Var2.setTextColor(pqb.f7);
                    nrb.h(pqb.e7, xgaVar.J0, m65Var2);
                    m65Var2.setText(sc6.M0(2131746089, null));
                    m65Var = m65Var2;
                }
            } else {
                frb frbVar2 = new frb(context, xgaVar.J0, (byte) 11);
                frbVar2.setItemAnimator(null);
                frbVar2.setLayoutAnimation(null);
                zr zrVar = new zr((byte) 17);
                zrVar.i1(0);
                frbVar2.setLayoutManager(zrVar);
                tga tgaVar = new tga(this, context, xgaVar.a, xgaVar.J0);
                this.I = tgaVar;
                frbVar2.setAdapter(tgaVar);
                frbVar2.setOnItemClickListener(new b69(this, (byte) 8));
                frbVar = frbVar2;
            }
            m65Var = frbVar;
        } else {
            hx8 hx8Var = new hx8(context, xgaVar.J0);
            hx8Var.G0 = true;
            hx8Var.n0 = true;
            m65Var = hx8Var;
        }
        return new na9(m65Var);
    }
}
