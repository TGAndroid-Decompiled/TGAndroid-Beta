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
public final class tna extends fg9 {
    public int H;
    public sna I;
    public int K;
    public final wna L;
    public final Context c;
    public final rna e;
    public pna f;
    public pna h;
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

    public tna(wna wnaVar, Context context) {
        this.L = wnaVar;
        this.c = context;
        ?? s4aVar = new s4a(false);
        this.e = s4aVar;
        s4aVar.a = new nx8(this, (byte) 15);
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
        pna pnaVar = this.h;
        if (pnaVar != null) {
            bm.r(pnaVar);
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
            tr3 tr3Var = Utilities.g;
            pna pnaVar2 = new pna(this, str, i, (byte) 0);
            this.f = pnaVar2;
            tr3Var.c(pnaVar2, 300L);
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
            wna wnaVar = this.L;
            if (wnaVar.v2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = wnaVar.v2.size() + i3;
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
    public final void t(hh9 hh9Var, int i) {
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
        wna wnaVar = this.L;
        wo6 wo6Var = wnaVar.L1;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((gg9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        rna rnaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((ko3) wnaVar.v2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = by2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User X1 = oj7.s1(wnaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = by2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = rnaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (B12 = bm.B1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new fs4(gyb.k6, wnaVar.H0), B12, str4.length() + B12, 33);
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
            if (view instanceof k49) {
                k49 k49Var = (k49) view;
                k49Var.z(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                k49Var.M = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof zna) {
                zna znaVar = (zna) view;
                if (wo6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                znaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            kna knaVar = (kna) arrayList.get(i4);
            j2 = knaVar.a.id;
            str2 = knaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) rnaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = by2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = rnaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (B1 = bm.B1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new fs4(gyb.k6, wnaVar.H0), B1, str6.length() + B1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof k49) {
            k49 k49Var2 = (k49) view;
            k49Var2.z(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            k49Var2.M = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof zna) {
            zna znaVar2 = (zna) view;
            if (wo6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            znaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        yb5 yb5Var;
        wyb wybVar;
        float f;
        wna wnaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (wnaVar.Y1 && wnaVar.f2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new tg9(-1, bm.M(f)));
                            yb5Var = view;
                        } else {
                            View znaVar = new zna(0, wnaVar.H0, context);
                            znaVar.setLayoutParams(new tg9(-1, bm.M(100.0f)));
                            yb5Var = znaVar;
                        }
                    } else {
                        wybVar = new sz8((byte) 7, context, this);
                    }
                } else {
                    yb5 yb5Var2 = new yb5(context, wnaVar.H0);
                    yb5Var2.setTextColor(gyb.Z6);
                    izb.h(gyb.Y6, wnaVar.H0, yb5Var2);
                    yb5Var2.setText(ki6.M0(2131746012, null));
                    yb5Var = yb5Var2;
                }
            } else {
                wyb wybVar2 = new wyb(context, wnaVar.H0, (byte) 11);
                wybVar2.setItemAnimator(null);
                wybVar2.setLayoutAnimation(null);
                ys ysVar = new ys((byte) 17);
                ysVar.i1(0);
                wybVar2.setLayoutManager(ysVar);
                sna snaVar = new sna(this, context, wnaVar.a, wnaVar.H0);
                this.I = snaVar;
                wybVar2.setAdapter(snaVar);
                wybVar2.setOnItemClickListener(new jc9(this, (byte) 9));
                wybVar = wybVar2;
            }
            yb5Var = wybVar;
        } else {
            k49 k49Var = new k49(context, wnaVar.H0);
            k49Var.F0 = true;
            k49Var.m0 = true;
            yb5Var = k49Var;
        }
        return new hh9(yb5Var);
    }
}
