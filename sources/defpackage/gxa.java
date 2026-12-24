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
public final class gxa extends to9 {
    public int K;
    public fxa L;
    public int N;
    public final jxa O;
    public final Context c;
    public final exa e;
    public dxa f;
    public dxa h;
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

    public gxa(jxa jxaVar, Context context) {
        this.O = jxaVar;
        this.c = context;
        ?? wdaVar = new wda(false);
        this.e = wdaVar;
        wdaVar.a = new eg9(this, (byte) 13);
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        dxa dxaVar = this.h;
        if (dxaVar != null) {
            cn.r(dxaVar);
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
            pv3 pv3Var = Utilities.g;
            dxa dxaVar2 = new dxa(this, str, i, (byte) 0);
            this.f = dxaVar2;
            pv3Var.c(dxaVar2, 300L);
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
            jxa jxaVar = this.O;
            if (jxaVar.y2.size() > 0) {
                int i2 = this.K;
                int i3 = i2 + 1;
                this.K = i3;
                this.y = i2;
                this.I = i3;
                this.K = jxaVar.y2.size() + i3;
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
    public final void t(vp9 vp9Var, int i) {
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
        jxa jxaVar = this.O;
        mv6 mv6Var = jxaVar.O1;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((uo9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        exa exaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.I;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((ds3) jxaVar.y2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = j03.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User a2 = pq7.v1(jxaVar.a).a2(Long.valueOf(tL_encryptedChat2.user_id));
                        if (a2 != null) {
                            j3 = a2.id;
                            m = j03.m(0, a2.first_name, a2.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = exaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (C12 = cn.C1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new fx4(l8c.k6, jxaVar.K0), C12, str4.length() + C12, 33);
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
            if (view instanceof tc9) {
                tc9 tc9Var = (tc9) view;
                tc9Var.v(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                tc9Var.P = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof mxa) {
                mxa mxaVar = (mxa) view;
                if (mv6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                mxaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            ywa ywaVar = (ywa) arrayList.get(i4);
            j2 = ywaVar.a.id;
            str2 = ywaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) exaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = j03.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = exaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (C1 = cn.C1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new fx4(l8c.k6, jxaVar.K0), C1, str6.length() + C1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof tc9) {
            tc9 tc9Var2 = (tc9) view;
            tc9Var2.v(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            tc9Var2.P = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof mxa) {
            mxa mxaVar2 = (mxa) view;
            if (mv6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            mxaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        vh5 vh5Var;
        b9c b9cVar;
        float f;
        jxa jxaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (jxaVar.b2 && jxaVar.i2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new hp9(-1, cn.M(f)));
                            vh5Var = view;
                        } else {
                            View mxaVar = new mxa(0, jxaVar.K0, context);
                            mxaVar.setLayoutParams(new hp9(-1, cn.M(100.0f)));
                            vh5Var = mxaVar;
                        }
                    } else {
                        b9cVar = new x79((byte) 7, context, this);
                    }
                } else {
                    vh5 vh5Var2 = new vh5(context, jxaVar.K0);
                    vh5Var2.setTextColor(l8c.Z6);
                    n9c.h(l8c.Y6, jxaVar.K0, vh5Var2);
                    vh5Var2.setText(xo6.M0(2131745931, null));
                    vh5Var = vh5Var2;
                }
            } else {
                b9c b9cVar2 = new b9c(context, jxaVar.K0, (byte) 11);
                b9cVar2.setItemAnimator(null);
                b9cVar2.setLayoutAnimation(null);
                au auVar = new au((byte) 17);
                auVar.i1(0);
                b9cVar2.setLayoutManager(auVar);
                fxa fxaVar = new fxa(this, context, jxaVar.a, jxaVar.K0);
                this.L = fxaVar;
                b9cVar2.setAdapter(fxaVar);
                b9cVar2.setOnItemClickListener(new ng9(this, (byte) 10));
                b9cVar = b9cVar2;
            }
            vh5Var = b9cVar;
        } else {
            tc9 tc9Var = new tc9(context, jxaVar.K0);
            tc9Var.I0 = true;
            tc9Var.p0 = true;
            vh5Var = tc9Var;
        }
        return new vp9(vh5Var);
    }
}
