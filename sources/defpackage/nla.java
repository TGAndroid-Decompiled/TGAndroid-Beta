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
public final class nla extends be9 {
    public int H;
    public mla I;
    public int K;
    public final qla L;
    public final Context c;
    public final lla e;
    public kla f;
    public kla h;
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

    public nla(qla qlaVar, Context context) {
        this.L = qlaVar;
        this.c = context;
        ?? u2aVar = new u2a(false);
        this.e = u2aVar;
        u2aVar.a = new n59(this, (byte) 13);
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        kla klaVar = this.h;
        if (klaVar != null) {
            ul.r(klaVar);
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
            ar3 ar3Var = Utilities.g;
            kla klaVar2 = new kla(this, str, i, (byte) 0);
            this.f = klaVar2;
            ar3Var.c(klaVar2, 300L);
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
            qla qlaVar = this.L;
            if (qlaVar.v2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = qlaVar.v2.size() + i3;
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
    public final void t(ef9 ef9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int A1;
        boolean z;
        boolean z2;
        TLObject tLObject;
        String str3;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        boolean z3;
        boolean z4;
        int A12;
        qla qlaVar = this.L;
        qm6 qm6Var = qlaVar.L1;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((ce9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        lla llaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((vn3) qlaVar.v2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = nx2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User X1 = qh7.s1(qlaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = nx2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = llaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (A12 = ul.A1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new lr4(svb.q6, qlaVar.H0), A12, str4.length() + A12, 33);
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
            if (view instanceof c29) {
                c29 c29Var = (c29) view;
                c29Var.z(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c29Var.M = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof tla) {
                tla tlaVar = (tla) view;
                if (qm6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tlaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            fla flaVar = (fla) arrayList.get(i4);
            j2 = flaVar.a.id;
            str2 = flaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) llaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = nx2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = llaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (A1 = ul.A1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new lr4(svb.q6, qlaVar.H0), A1, str6.length() + A1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof c29) {
            c29 c29Var2 = (c29) view;
            c29Var2.z(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            c29Var2.M = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof tla) {
            tla tlaVar2 = (tla) view;
            if (qm6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            tlaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        w95 w95Var;
        iwb iwbVar;
        float f;
        qla qlaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (qlaVar.Y1 && qlaVar.f2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new qe9(-1, ul.M(f)));
                            w95Var = view;
                        } else {
                            View tlaVar = new tla(0, qlaVar.H0, context);
                            tlaVar.setLayoutParams(new qe9(-1, ul.M(100.0f)));
                            w95Var = tlaVar;
                        }
                    } else {
                        iwbVar = new ox8((byte) 7, context, this);
                    }
                } else {
                    w95 w95Var2 = new w95(context, qlaVar.H0);
                    w95Var2.setTextColor(svb.f7);
                    qwb.h(svb.e7, qlaVar.H0, w95Var2);
                    w95Var2.setText(fg6.M0(2131746045, null));
                    w95Var = w95Var2;
                }
            } else {
                iwb iwbVar2 = new iwb(context, qlaVar.H0, (byte) 11);
                iwbVar2.setItemAnimator(null);
                iwbVar2.setLayoutAnimation(null);
                rs rsVar = new rs((byte) 17);
                rsVar.i1(0);
                iwbVar2.setLayoutManager(rsVar);
                mla mlaVar = new mla(this, context, qlaVar.a, qlaVar.H0);
                this.I = mlaVar;
                iwbVar2.setAdapter(mlaVar);
                iwbVar2.setOnItemClickListener(new ua9(this, (byte) 8));
                iwbVar = iwbVar2;
            }
            w95Var = iwbVar;
        } else {
            c29 c29Var = new c29(context, qlaVar.H0);
            c29Var.F0 = true;
            c29Var.m0 = true;
            w95Var = c29Var;
        }
        return new ef9(w95Var);
    }
}
