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
public final class qva extends an9 {
    public int K;
    public pva L;
    public int N;
    public final tva O;
    public final Context c;
    public final ova e;
    public nva f;
    public nva h;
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

    public qva(tva tvaVar, Context context) {
        this.O = tvaVar;
        this.c = context;
        ?? icaVar = new ica(false);
        this.e = icaVar;
        icaVar.a = new kf8(this, (byte) 23);
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        nva nvaVar = this.h;
        if (nvaVar != null) {
            cm.r(nvaVar);
            this.h = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, true, true, true, 0L, false, 0, 0);
        f();
        this.O.x0(true);
        if (TextUtils.isEmpty(str)) {
            this.O.C0();
            this.r = -1;
            this.M = false;
        } else {
            this.M = true;
            int i = this.r + 1;
            this.r = i;
            this.O.K1.e(true, true);
            iu3 iu3Var = Utilities.g;
            nva nvaVar2 = new nva(this, str, i, (byte) 0);
            this.f = nvaVar2;
            iu3Var.c(nvaVar2, 300L);
        }
        this.O.x0(false);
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
            tva tvaVar = this.O;
            if (tvaVar.y2.size() > 0) {
                int i2 = this.K;
                int i3 = i2 + 1;
                this.K = i3;
                this.y = i2;
                this.I = i3;
                this.K = tvaVar.y2.size() + i3;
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
    public final void t(co9 co9Var, int i) {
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
        tva tvaVar = this.O;
        cu6 cu6Var = tvaVar.O1;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((bn9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ova ovaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.I;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((zq3) tvaVar.y2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = gz2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User X1 = ep7.s1(tvaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = gz2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = ovaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (B12 = cm.B1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new bw4(j6c.k6, tvaVar.K0), B12, str4.length() + B12, 33);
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
            if (view instanceof cb9) {
                cb9 cb9Var = (cb9) view;
                cb9Var.x(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                cb9Var.P = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof xva) {
                xva xvaVar = (xva) view;
                if (cu6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                xvaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            iva ivaVar = (iva) arrayList.get(i4);
            j2 = ivaVar.a.id;
            str2 = ivaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) ovaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = gz2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = ovaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (B1 = cm.B1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new bw4(j6c.k6, tvaVar.K0), B1, str6.length() + B1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof cb9) {
            cb9 cb9Var2 = (cb9) view;
            cb9Var2.x(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            cb9Var2.P = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof xva) {
            xva xvaVar2 = (xva) view;
            if (cu6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            xvaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        og5 og5Var;
        a7c a7cVar;
        float f;
        tva tvaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (tvaVar.b2 && tvaVar.i2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new on9(-1, cm.M(f)));
                            og5Var = view;
                        } else {
                            View xvaVar = new xva(0, tvaVar.K0, context);
                            xvaVar.setLayoutParams(new on9(-1, cm.M(100.0f)));
                            og5Var = xvaVar;
                        }
                    } else {
                        a7cVar = new l69((byte) 7, context, this);
                    }
                } else {
                    og5 og5Var2 = new og5(context, tvaVar.K0);
                    og5Var2.setTextColor(j6c.Z6);
                    m7c.h(j6c.Y6, tvaVar.K0, og5Var2);
                    og5Var2.setText(on6.M0(2131745976, null));
                    og5Var = og5Var2;
                }
            } else {
                a7c a7cVar2 = new a7c(context, tvaVar.K0, (byte) 11);
                a7cVar2.setItemAnimator(null);
                a7cVar2.setLayoutAnimation(null);
                zs zsVar = new zs((byte) 17);
                zsVar.i1(0);
                a7cVar2.setLayoutManager(zsVar);
                pva pvaVar = new pva(this, context, tvaVar.a, tvaVar.K0);
                this.L = pvaVar;
                a7cVar2.setAdapter(pvaVar);
                a7cVar2.setOnItemClickListener(new fj9(this, (byte) 9));
                a7cVar = a7cVar2;
            }
            og5Var = a7cVar;
        } else {
            cb9 cb9Var = new cb9(context, tvaVar.K0);
            cb9Var.I0 = true;
            cb9Var.p0 = true;
            og5Var = cb9Var;
        }
        return new co9(og5Var);
    }
}
