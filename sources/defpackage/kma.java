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
public final class kma extends gf9 {
    public int H;
    public jma I;
    public int K;
    public final nma L;
    public final Context c;
    public final ima e;
    public gma f;
    public gma h;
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

    public kma(nma nmaVar, Context context) {
        this.L = nmaVar;
        this.c = context;
        ?? p3aVar = new p3a(false);
        this.e = p3aVar;
        p3aVar.a = new wl8(this, (byte) 17);
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        gma gmaVar = this.h;
        if (gmaVar != null) {
            bm.r(gmaVar);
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
            dr3 dr3Var = Utilities.g;
            gma gmaVar2 = new gma(this, str, i, (byte) 0);
            this.f = gmaVar2;
            dr3Var.c(gmaVar2, 300L);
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
            nma nmaVar = this.L;
            if (nmaVar.v2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = nmaVar.v2.size() + i3;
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
    public final void t(ig9 ig9Var, int i) {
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
        nma nmaVar = this.L;
        wn6 wn6Var = nmaVar.L1;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((hf9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ima imaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((yn3) nmaVar.v2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = sx2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User X1 = xi7.s1(nmaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = sx2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = imaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (B12 = bm.B1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new rr4(nwb.q6, nmaVar.H0), B12, str4.length() + B12, 33);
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
            if (view instanceof m39) {
                m39 m39Var = (m39) view;
                m39Var.x(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                m39Var.M = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof qma) {
                qma qmaVar = (qma) view;
                if (wn6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                qmaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            bma bmaVar = (bma) arrayList.get(i4);
            j2 = bmaVar.a.id;
            str2 = bmaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) imaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = sx2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = imaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (B1 = bm.B1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new rr4(nwb.q6, nmaVar.H0), B1, str6.length() + B1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof m39) {
            m39 m39Var2 = (m39) view;
            m39Var2.x(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            m39Var2.M = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof qma) {
            qma qmaVar2 = (qma) view;
            if (wn6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            qmaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        bb5 bb5Var;
        dxb dxbVar;
        float f;
        nma nmaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (nmaVar.Y1 && nmaVar.f2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new uf9(-1, bm.M(f)));
                            bb5Var = view;
                        } else {
                            View qmaVar = new qma(0, nmaVar.H0, context);
                            qmaVar.setLayoutParams(new uf9(-1, bm.M(100.0f)));
                            bb5Var = qmaVar;
                        }
                    } else {
                        dxbVar = new uy8((byte) 7, context, this);
                    }
                } else {
                    bb5 bb5Var2 = new bb5(context, nmaVar.H0);
                    bb5Var2.setTextColor(nwb.f7);
                    lxb.h(nwb.e7, nmaVar.H0, bb5Var2);
                    bb5Var2.setText(kh6.M0(2131746036, null));
                    bb5Var = bb5Var2;
                }
            } else {
                dxb dxbVar2 = new dxb(context, nmaVar.H0, (byte) 11);
                dxbVar2.setItemAnimator(null);
                dxbVar2.setLayoutAnimation(null);
                xs xsVar = new xs((byte) 17);
                xsVar.i1(0);
                dxbVar2.setLayoutManager(xsVar);
                jma jmaVar = new jma(this, context, nmaVar.a, nmaVar.H0);
                this.I = jmaVar;
                dxbVar2.setAdapter(jmaVar);
                dxbVar2.setOnItemClickListener(new lb9(this, (byte) 9));
                dxbVar = dxbVar2;
            }
            bb5Var = dxbVar;
        } else {
            m39 m39Var = new m39(context, nmaVar.H0);
            m39Var.F0 = true;
            m39Var.m0 = true;
            bb5Var = m39Var;
        }
        return new ig9(bb5Var);
    }
}
