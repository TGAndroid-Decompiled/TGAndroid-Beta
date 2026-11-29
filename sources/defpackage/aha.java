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
public final class aha extends t99 {
    public int H;
    public zga I;
    public int K;
    public final dha L;
    public final Context c;
    public final yga e;
    public xga f;
    public xga h;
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

    public aha(dha dhaVar, Context context) {
        this.L = dhaVar;
        this.c = context;
        ?? ky9Var = new ky9(false);
        this.e = ky9Var;
        ky9Var.a = new ha9(this, (byte) 10);
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        xga xgaVar = this.h;
        if (xgaVar != null) {
            hm.r(xgaVar);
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
            aq3 aq3Var = Utilities.g;
            xga xgaVar2 = new xga(this, str, i, (byte) 0);
            this.f = xgaVar2;
            aq3Var.d(xgaVar2, 300L);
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
            dha dhaVar = this.L;
            if (dhaVar.z2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = dhaVar.z2.size() + i3;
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
    public final void t(xa9 xa9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int y1;
        boolean z;
        boolean z2;
        TLObject tLObject;
        String str3;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        boolean z3;
        boolean z4;
        int y12;
        dha dhaVar = this.L;
        zj6 zj6Var = dhaVar.P1;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((u99) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        yga ygaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((zm3) dhaVar.z2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = rw2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User Y1 = ye7.t1(dhaVar.a).Y1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (Y1 != null) {
                            j3 = Y1.id;
                            m = rw2.m(0, Y1.first_name, Y1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = ygaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (y12 = hm.y1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new kp4(brb.q6, dhaVar.J0), y12, str4.length() + y12, 33);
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
            if (view instanceof rx8) {
                rx8 rx8Var = (rx8) view;
                rx8Var.z(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                rx8Var.N = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof hha) {
                hha hhaVar = (hha) view;
                if (zj6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                hhaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            sga sgaVar = (sga) arrayList.get(i4);
            j2 = sgaVar.a.id;
            str2 = sgaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) ygaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = rw2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = ygaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (y1 = hm.y1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new kp4(brb.q6, dhaVar.J0), y1, str6.length() + y1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof rx8) {
            rx8 rx8Var2 = (rx8) view;
            rx8Var2.z(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            rx8Var2.N = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof hha) {
            hha hhaVar2 = (hha) view;
            if (zj6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            hhaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        h75 h75Var;
        float f;
        dha dhaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (dhaVar.c2 && dhaVar.j2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new ja9(-1, hm.L(f)));
                            h75Var = view;
                        } else {
                            View hhaVar = new hha(0, dhaVar.J0, context);
                            hhaVar.setLayoutParams(new ja9(-1, hm.L(100.0f)));
                            h75Var = hhaVar;
                        }
                    } else {
                        h75Var = new fi9((byte) 5, context, this);
                    }
                } else {
                    h75 h75Var2 = new h75(context, dhaVar.J0);
                    h75Var2.setTextColor(brb.f7);
                    asb.h(brb.e7, dhaVar.J0, h75Var2);
                    h75Var2.setText(nd6.M0(2131746065, null));
                    h75Var = h75Var2;
                }
            } else {
                srb srbVar = new srb(context, dhaVar.J0, (byte) 11);
                srbVar.setItemAnimator(null);
                srbVar.setLayoutAnimation(null);
                zs zsVar = new zs((byte) 17);
                zsVar.i1(0);
                srbVar.setLayoutManager(zsVar);
                zga zgaVar = new zga(this, context, dhaVar.a, dhaVar.J0);
                this.I = zgaVar;
                srbVar.setAdapter(zgaVar);
                srbVar.setOnItemClickListener(new u59(this, (byte) 9));
                h75Var = srbVar;
            }
        } else {
            rx8 rx8Var = new rx8(context, dhaVar.J0);
            rx8Var.G0 = true;
            rx8Var.n0 = true;
            h75Var = rx8Var;
        }
        return new xa9(h75Var);
    }
}
