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
public final class f5a extends la {
    public final wqb d;
    public final Context e;
    public u99 f;
    public ArrayList n;
    public boolean s;
    public h75 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public f5a(wqb wqbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = wqbVar;
        kk9 kk9Var = new kk9(this, (byte) 4);
        nh7 a0 = nh7.a0(aec.t0);
        a0.a.c(new x30(a0, kk9Var, (byte) 9));
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull O0 = ye7.t1(aec.t0).O0(chat.id);
        if (O0 != null && (i = O0.participants_count) > 0) {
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
            return ((e5a) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            e5a e5aVar = (e5a) arrayList.get(i);
            int i4 = xa9Var.f;
            View view = xa9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                w5a w5aVar = (w5a) view;
                e5aVar.getClass();
                TLRPC.User user = e5aVar.c;
                if (user != null) {
                    w5aVar.setUser(user);
                    String str = e5aVar.g;
                    if (str != null) {
                        w5aVar.setSubtitle(str);
                        asb.W(w5aVar.e, brb.r5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = e5aVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            w5aVar.setUser(aec.h(aec.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            w5aVar.setUser(ye7.t1(aec.t0).Y1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(inputPeer.chat_id));
                            w5aVar.h(F(N0), N0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat N02 = ye7.t1(aec.t0).N0(Long.valueOf(inputPeer.channel_id));
                            w5aVar.h(F(N02), N02);
                        }
                    }
                }
                w5aVar.c(e5aVar.j, false);
                w5aVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((e5a) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                w5aVar.setDivider(z);
                if (i6 < this.n.size() && ((e5a) this.n.get(i6)).a == 7) {
                    w5aVar.setDivider(false);
                }
                w5aVar.setOptions(e5aVar.m);
                qec qecVar = e5aVar.n;
                qec qecVar2 = e5aVar.o;
                ImageView imageView = w5aVar.G;
                ImageView imageView2 = w5aVar.E;
                if (qecVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                w5aVar.y = z2;
                if (z2 && w5aVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(qecVar);
                if (qecVar2 == null) {
                    z3 = false;
                }
                w5aVar.F = z3;
                if (z3 && w5aVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(qecVar2);
                w5aVar.g(this.E, false);
            } else if (i4 == 6) {
                n5a n5aVar = (n5a) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((e5a) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                n5aVar.w = e5aVar.e;
                n5aVar.f();
                n5aVar.setDivider(z3);
                n5aVar.c(e5aVar.j, false);
            } else if (i4 == -1) {
                int i7 = e5aVar.k;
                if (i7 < 0) {
                    i7 = (int) (hm.q.y * 0.3f);
                }
                view.setLayoutParams(new ja9(-1, i7));
            } else if (i4 == 7) {
                ((p5a) view).setLetter(e5aVar.f);
            } else if (i4 == 5) {
                try {
                    ((v5b) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                h75 h75Var = (h75) view;
                if (TextUtils.equals(h75Var.getText(), e5aVar.f)) {
                    String str2 = e5aVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    h75Var.a(str2, e5aVar.l);
                } else {
                    h75Var.setText(uw3.p(e5aVar.f, h75Var.getTextView(), null));
                    if (!TextUtils.isEmpty(e5aVar.g)) {
                        String str3 = e5aVar.g;
                        jmb jmbVar = e5aVar.l;
                        sj sjVar = h75Var.b;
                        sjVar.c(str3, false, true);
                        sjVar.setOnClickListener(jmbVar);
                        sjVar.setVisibility(0);
                    }
                }
                this.w = h75Var;
            } else if (i4 == 9) {
                tnb tnbVar = (tnb) view;
                tnbVar.g(brb.v6, brb.u6);
                tnbVar.o(e5aVar.i, e5aVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != e5aVar.p) {
                    hm.B2(e5aVar.p);
                    frameLayout.addView(e5aVar.p, dve.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View h75Var;
        w5a w5aVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            w5aVar = view;
        } else if (i == 3) {
            w5aVar = new w5a(this.e, this.x, this.y, this.d, this.s);
        } else {
            wqb wqbVar = this.d;
            if (i == 5) {
                v5b v5bVar = new v5b(context, null, 1, wqbVar);
                v5bVar.d.setText(nd6.M0(2131747866, null));
                v5bVar.e.setText(nd6.M0(2131745503, null));
                v5bVar.a.setTranslationY(hm.L(24.0f));
                w5aVar = v5bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    h75Var = new p5a(context, wqbVar);
                    h75Var.setTag(-33024);
                    if (z) {
                        h75Var.setBackground(null);
                    }
                } else if (i == 6) {
                    h75Var = new n5a(context, wqbVar);
                    h75Var.setTag(-33024);
                    if (z) {
                        h75Var.setBackground(null);
                    }
                } else if (i == 8) {
                    h75Var = new h75(context, wqbVar);
                    h75Var.setTag(-33024);
                    if (z) {
                        h75Var.setBackground(null);
                    }
                } else if (i == 9) {
                    tnb tnbVar = new tnb(context, wqbVar);
                    tnbVar.n = (byte) 16;
                    tnbVar.x = 19;
                    w5aVar = tnbVar;
                } else if (i == 10) {
                    w5aVar = new FrameLayout(context);
                } else {
                    w5aVar = new View(context);
                }
                w5aVar = h75Var;
            }
        }
        return new xa9(w5aVar);
    }

    @Override
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof w5a) {
            ((w5a) view).g(this.E, false);
        }
    }
}
