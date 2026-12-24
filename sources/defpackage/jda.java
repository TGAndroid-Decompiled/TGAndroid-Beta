package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class jda extends oa {
    public final k0c d;
    public final Context e;
    public bi9 f;
    public ArrayList n;
    public boolean s;
    public ec5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public jda(k0c k0cVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = k0cVar;
        gr9 gr9Var = new gr9(this, (byte) 5);
        en7 a0 = en7.a0(znc.t0);
        a0.a.b(new d40(a0, gr9Var, (byte) 9));
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = pk7.u1(znc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        if (!hashMap.isEmpty() && (num = (Integer) hashMap.get(Long.valueOf(chat.id))) != null) {
            return num.intValue();
        }
        return chat.participants_count;
    }

    public final void G() {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            g(this.n.size() - 1);
        }
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            return ((ida) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            ida idaVar = (ida) arrayList.get(i);
            int i4 = cj9Var.f;
            View view = cj9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                aea aeaVar = (aea) view;
                idaVar.getClass();
                TLRPC.User user = idaVar.c;
                if (user != null) {
                    aeaVar.setUser(user);
                    String str = idaVar.g;
                    if (str != null) {
                        aeaVar.setSubtitle(str);
                        r1c.W(aeaVar.e, p0c.l5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = idaVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            aeaVar.setUser(znc.h(znc.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            aeaVar.setUser(pk7.u1(znc.t0).Z1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = pk7.u1(znc.t0).M0(Long.valueOf(inputPeer.chat_id));
                            aeaVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = pk7.u1(znc.t0).M0(Long.valueOf(inputPeer.channel_id));
                            aeaVar.h(F(M02), M02);
                        }
                    }
                }
                aeaVar.c(idaVar.j, false);
                aeaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((ida) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                aeaVar.setDivider(z);
                if (i6 < this.n.size() && ((ida) this.n.get(i6)).a == 7) {
                    aeaVar.setDivider(false);
                }
                aeaVar.setOptions(idaVar.m);
                poc pocVar = idaVar.n;
                poc pocVar2 = idaVar.o;
                ImageView imageView = aeaVar.G;
                ImageView imageView2 = aeaVar.E;
                if (pocVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                aeaVar.y = z2;
                if (z2 && aeaVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(pocVar);
                if (pocVar2 == null) {
                    z3 = false;
                }
                aeaVar.F = z3;
                if (z3 && aeaVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(pocVar2);
                aeaVar.g(this.E, false);
            } else if (i4 == 6) {
                rda rdaVar = (rda) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((ida) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                rdaVar.w = idaVar.e;
                rdaVar.f();
                rdaVar.setDivider(z3);
                rdaVar.c(idaVar.j, false);
            } else if (i4 == -1) {
                int i7 = idaVar.k;
                if (i7 < 0) {
                    i7 = (int) (bm.q.y * 0.3f);
                }
                view.setLayoutParams(new oi9(-1, i7));
            } else if (i4 == 7) {
                ((tda) view).setLetter(idaVar.f);
            } else if (i4 == 5) {
                try {
                    ((teb) view).b.getImageReceiver().u0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                ec5 ec5Var = (ec5) view;
                if (TextUtils.equals(ec5Var.getText(), idaVar.f)) {
                    String str2 = idaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    ec5Var.a(str2, idaVar.l);
                } else {
                    ec5Var.setText(sy3.q(idaVar.f, ec5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(idaVar.g)) {
                        String str3 = idaVar.g;
                        sub subVar = idaVar.l;
                        mj mjVar = ec5Var.b;
                        mjVar.c(str3, false, true);
                        mjVar.setOnClickListener(subVar);
                        mjVar.setVisibility(0);
                    }
                }
                this.w = ec5Var;
            } else if (i4 == 9) {
                gxb gxbVar = (gxb) view;
                gxbVar.g(p0c.p6, p0c.o6);
                gxbVar.o(idaVar.i, idaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != idaVar.p) {
                    bm.F2(idaVar.p);
                    frameLayout.addView(idaVar.p, n6f.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View ec5Var;
        aea aeaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            aeaVar = view;
        } else if (i == 3) {
            aeaVar = new aea(this.e, this.x, this.y, this.d, this.s);
        } else {
            k0c k0cVar = this.d;
            if (i == 5) {
                teb tebVar = new teb(context, null, 1, k0cVar);
                tebVar.d.setText(wi6.M0(2131747764, null));
                tebVar.e.setText(wi6.M0(2131745397, null));
                tebVar.a.setTranslationY(bm.M(24.0f));
                aeaVar = tebVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    ec5Var = new tda(context, k0cVar);
                    ec5Var.setTag(-33024);
                    if (z) {
                        ec5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    ec5Var = new rda(context, k0cVar);
                    ec5Var.setTag(-33024);
                    if (z) {
                        ec5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    ec5Var = new ec5(context, k0cVar);
                    ec5Var.setTag(-33024);
                    if (z) {
                        ec5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    gxb gxbVar = new gxb(context, k0cVar);
                    gxbVar.n = (byte) 16;
                    gxbVar.y = 19;
                    aeaVar = gxbVar;
                } else if (i == 10) {
                    aeaVar = new FrameLayout(context);
                } else {
                    aeaVar = new View(context);
                }
                aeaVar = ec5Var;
            }
        }
        return new cj9(aeaVar);
    }

    @Override
    public final void y(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof aea) {
            ((aea) view).g(this.E, false);
        }
    }
}
