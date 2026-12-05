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
public final class cla extends sd9 {
    public int H;
    public bla I;
    public int K;
    public final fla L;
    public final Context c;
    public final ala e;
    public zka f;
    public zka h;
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

    public cla(fla flaVar, Context context) {
        this.L = flaVar;
        this.c = context;
        ?? j2aVar = new j2a(false);
        this.e = j2aVar;
        j2aVar.a = new e59(this, (byte) 13);
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        zka zkaVar = this.h;
        if (zkaVar != null) {
            pl.r(zkaVar);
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
            vq3 vq3Var = Utilities.g;
            zka zkaVar2 = new zka(this, str, i, (byte) 0);
            this.f = zkaVar2;
            vq3Var.c(zkaVar2, 300L);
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
            fla flaVar = this.L;
            if (flaVar.v2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = flaVar.v2.size() + i3;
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
    public final void t(ue9 ue9Var, int i) {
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
        fla flaVar = this.L;
        lm6 lm6Var = flaVar.L1;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((td9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ala alaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((pn3) flaVar.v2.get(i - i3)).a;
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
                        TLRPC.User X1 = kh7.s1(flaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = ix2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = alaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (A12 = pl.A1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new jr4(lvb.q6, flaVar.H0), A12, str4.length() + A12, 33);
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
            if (view instanceof t19) {
                t19 t19Var = (t19) view;
                t19Var.x(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                t19Var.N = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof ila) {
                ila ilaVar = (ila) view;
                if (lm6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ilaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            uka ukaVar = (uka) arrayList.get(i4);
            j2 = ukaVar.a.id;
            str2 = ukaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) alaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = ix2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = alaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (A1 = pl.A1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new jr4(lvb.q6, flaVar.H0), A1, str6.length() + A1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof t19) {
            t19 t19Var2 = (t19) view;
            t19Var2.x(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            t19Var2.N = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof ila) {
            ila ilaVar2 = (ila) view;
            if (lm6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            ilaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        q95 q95Var;
        bwb bwbVar;
        float f;
        fla flaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (flaVar.Y1 && flaVar.f2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new ge9(-1, pl.M(f)));
                            q95Var = view;
                        } else {
                            View ilaVar = new ila(0, flaVar.H0, context);
                            ilaVar.setLayoutParams(new ge9(-1, pl.M(100.0f)));
                            q95Var = ilaVar;
                        }
                    } else {
                        bwbVar = new fx8((byte) 6, context, this);
                    }
                } else {
                    q95 q95Var2 = new q95(context, flaVar.H0);
                    q95Var2.setTextColor(lvb.f7);
                    jwb.h(lvb.e7, flaVar.H0, q95Var2);
                    q95Var2.setText(ag6.M0(2131746044, null));
                    q95Var = q95Var2;
                }
            } else {
                bwb bwbVar2 = new bwb(context, flaVar.H0, (byte) 11);
                bwbVar2.setItemAnimator(null);
                bwbVar2.setLayoutAnimation(null);
                ms msVar = new ms((byte) 17);
                msVar.i1(0);
                bwbVar2.setLayoutManager(msVar);
                bla blaVar = new bla(this, context, flaVar.a, flaVar.H0);
                this.I = blaVar;
                bwbVar2.setAdapter(blaVar);
                bwbVar2.setOnItemClickListener(new la9(this, (byte) 8));
                bwbVar = bwbVar2;
            }
            q95Var = bwbVar;
        } else {
            t19 t19Var = new t19(context, flaVar.H0);
            t19Var.G0 = true;
            t19Var.n0 = true;
            q95Var = t19Var;
        }
        return new ue9(q95Var);
    }
}
