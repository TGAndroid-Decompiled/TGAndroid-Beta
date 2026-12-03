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
public final class vja extends kc9 {
    public int H;
    public uja I;
    public int K;
    public final yja L;
    public final Context c;
    public final tja e;
    public sja f;
    public sja h;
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

    public vja(yja yjaVar, Context context) {
        this.L = yjaVar;
        this.c = context;
        ?? b1aVar = new b1a(false);
        this.e = b1aVar;
        b1aVar.a = new fw8(this, (byte) 13);
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
        sja sjaVar = this.h;
        if (sjaVar != null) {
            ol.r(sjaVar);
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
            uq3 uq3Var = Utilities.g;
            sja sjaVar2 = new sja(this, str, i, (byte) 0);
            this.f = sjaVar2;
            uq3Var.d(sjaVar2, 300L);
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
            yja yjaVar = this.L;
            if (yjaVar.v2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = yjaVar.v2.size() + i3;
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
    public final void t(od9 od9Var, int i) {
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
        yja yjaVar = this.L;
        zl6 zl6Var = yjaVar.L1;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((lc9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        tja tjaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((pn3) yjaVar.v2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = ix2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User X1 = yg7.s1(yjaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = ix2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = tjaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (z12 = ol.z1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new zq4(wtb.q6, yjaVar.H0), z12, str4.length() + z12, 33);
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
            if (view instanceof k09) {
                k09 k09Var = (k09) view;
                k09Var.y(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                k09Var.N = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof bka) {
                bka bkaVar = (bka) view;
                if (zl6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bkaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            nja njaVar = (nja) arrayList.get(i4);
            j2 = njaVar.a.id;
            str2 = njaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) tjaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = ix2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = tjaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (z1 = ol.z1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new zq4(wtb.q6, yjaVar.H0), z1, str6.length() + z1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof k09) {
            k09 k09Var2 = (k09) view;
            k09Var2.y(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            k09Var2.N = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof bka) {
            bka bkaVar2 = (bka) view;
            if (zl6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            bkaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        g95 g95Var;
        mub mubVar;
        float f;
        yja yjaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (yjaVar.Y1 && yjaVar.f2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new ad9(-1, ol.M(f)));
                            g95Var = view;
                        } else {
                            View bkaVar = new bka(0, yjaVar.H0, context);
                            bkaVar.setLayoutParams(new ad9(-1, ol.M(100.0f)));
                            g95Var = bkaVar;
                        }
                    } else {
                        mubVar = new xv8((byte) 6, context, this);
                    }
                } else {
                    g95 g95Var2 = new g95(context, yjaVar.H0);
                    g95Var2.setTextColor(wtb.f7);
                    uub.h(wtb.e7, yjaVar.H0, g95Var2);
                    g95Var2.setText(of6.M0(2131746084, null));
                    g95Var = g95Var2;
                }
            } else {
                mub mubVar2 = new mub(context, yjaVar.H0, (byte) 11);
                mubVar2.setItemAnimator(null);
                mubVar2.setLayoutAnimation(null);
                ls lsVar = new ls((byte) 17);
                lsVar.i1(0);
                mubVar2.setLayoutManager(lsVar);
                uja ujaVar = new uja(this, context, yjaVar.a, yjaVar.H0);
                this.I = ujaVar;
                mubVar2.setAdapter(ujaVar);
                mubVar2.setOnItemClickListener(new c99(this, (byte) 8));
                mubVar = mubVar2;
            }
            g95Var = mubVar;
        } else {
            k09 k09Var = new k09(context, yjaVar.H0);
            k09Var.G0 = true;
            k09Var.n0 = true;
            g95Var = k09Var;
        }
        return new od9(g95Var);
    }
}
