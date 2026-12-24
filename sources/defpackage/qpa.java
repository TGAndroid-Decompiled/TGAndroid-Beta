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
public final class qpa extends ai9 {
    public int H;
    public ppa I;
    public int K;
    public final tpa L;
    public final Context c;
    public final opa e;
    public npa f;
    public npa h;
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

    public qpa(tpa tpaVar, Context context) {
        this.L = tpaVar;
        this.c = context;
        ?? m6aVar = new m6a(false);
        this.e = m6aVar;
        m6aVar.a = new wh8(this, (byte) 17);
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
        npa npaVar = this.h;
        if (npaVar != null) {
            bm.r(npaVar);
            this.h = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, true, true, true, 0L, false, 0, 0);
        f();
        this.L.z0(true);
        if (TextUtils.isEmpty(str)) {
            this.L.D0();
            this.r = -1;
            this.J = false;
        } else {
            this.J = true;
            int i = this.r + 1;
            this.r = i;
            this.L.H1.e(true, true);
            wr3 wr3Var = Utilities.g;
            npa npaVar2 = new npa(this, str, i, (byte) 0);
            this.f = npaVar2;
            wr3Var.c(npaVar2, 300L);
        }
        this.L.z0(false);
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
            tpa tpaVar = this.L;
            if (tpaVar.v2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = tpaVar.v2.size() + i3;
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
    public final void t(cj9 cj9Var, int i) {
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
        tpa tpaVar = this.L;
        kp6 kp6Var = tpaVar.L1;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((bi9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        opa opaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((lo3) tpaVar.v2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = yx2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User Z1 = pk7.u1(tpaVar.a).Z1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (Z1 != null) {
                            j3 = Z1.id;
                            m = yx2.m(0, Z1.first_name, Z1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = opaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (C12 = bm.C1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new fs4(p0c.k6, tpaVar.H0), C12, str4.length() + C12, 33);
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
            if (view instanceof d69) {
                d69 d69Var = (d69) view;
                d69Var.x(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                d69Var.M = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof wpa) {
                wpa wpaVar = (wpa) view;
                if (kp6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                wpaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            ipa ipaVar = (ipa) arrayList.get(i4);
            j2 = ipaVar.a.id;
            str2 = ipaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) opaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = yx2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = opaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (C1 = bm.C1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new fs4(p0c.k6, tpaVar.H0), C1, str6.length() + C1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof d69) {
            d69 d69Var2 = (d69) view;
            d69Var2.x(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            d69Var2.M = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof wpa) {
            wpa wpaVar2 = (wpa) view;
            if (kp6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            wpaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ec5 ec5Var;
        f1c f1cVar;
        float f;
        tpa tpaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (tpaVar.Y1 && tpaVar.f2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new oi9(-1, bm.M(f)));
                            ec5Var = view;
                        } else {
                            View wpaVar = new wpa(0, tpaVar.H0, context);
                            wpaVar.setLayoutParams(new oi9(-1, bm.M(100.0f)));
                            ec5Var = wpaVar;
                        }
                    } else {
                        f1cVar = new g19((byte) 7, context, this);
                    }
                } else {
                    ec5 ec5Var2 = new ec5(context, tpaVar.H0);
                    ec5Var2.setTextColor(p0c.Z6);
                    r1c.h(p0c.Y6, tpaVar.H0, ec5Var2);
                    ec5Var2.setText(wi6.M0(2131745962, null));
                    ec5Var = ec5Var2;
                }
            } else {
                f1c f1cVar2 = new f1c(context, tpaVar.H0, (byte) 11);
                f1cVar2.setItemAnimator(null);
                f1cVar2.setLayoutAnimation(null);
                ys ysVar = new ys((byte) 17);
                ysVar.i1(0);
                f1cVar2.setLayoutManager(ysVar);
                ppa ppaVar = new ppa(this, context, tpaVar.a, tpaVar.H0);
                this.I = ppaVar;
                f1cVar2.setAdapter(ppaVar);
                f1cVar2.setOnItemClickListener(new fe9(this, (byte) 9));
                f1cVar = f1cVar2;
            }
            ec5Var = f1cVar;
        } else {
            d69 d69Var = new d69(context, tpaVar.H0);
            d69Var.F0 = true;
            d69Var.m0 = true;
            ec5Var = d69Var;
        }
        return new cj9(ec5Var);
    }
}
