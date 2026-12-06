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
public final class q9a extends na {
    public final nvb d;
    public final Context e;
    public ce9 f;
    public ArrayList n;
    public boolean s;
    public w95 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public q9a(nvb nvbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = nvbVar;
        ax9 ax9Var = new ax9(this, (byte) 3);
        gk7 a0 = gk7.a0(uic.t0);
        a0.a.b(new c40(a0, ax9Var, (byte) 8));
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = qh7.s1(uic.t0).N0(chat.id);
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
            return ((p9a) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            p9a p9aVar = (p9a) arrayList.get(i);
            int i4 = ef9Var.f;
            View view = ef9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                haa haaVar = (haa) view;
                p9aVar.getClass();
                TLRPC.User user = p9aVar.c;
                if (user != null) {
                    haaVar.setUser(user);
                    String str = p9aVar.g;
                    if (str != null) {
                        haaVar.setSubtitle(str);
                        qwb.W(haaVar.e, svb.r5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = p9aVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            haaVar.setUser(uic.h(uic.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            haaVar.setUser(qh7.s1(uic.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = qh7.s1(uic.t0).M0(Long.valueOf(inputPeer.chat_id));
                            haaVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = qh7.s1(uic.t0).M0(Long.valueOf(inputPeer.channel_id));
                            haaVar.h(F(M02), M02);
                        }
                    }
                }
                haaVar.c(p9aVar.j, false);
                haaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((p9a) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                haaVar.setDivider(z);
                if (i6 < this.n.size() && ((p9a) this.n.get(i6)).a == 7) {
                    haaVar.setDivider(false);
                }
                haaVar.setOptions(p9aVar.m);
                ljc ljcVar = p9aVar.n;
                ljc ljcVar2 = p9aVar.o;
                ImageView imageView = haaVar.G;
                ImageView imageView2 = haaVar.E;
                if (ljcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                haaVar.y = z2;
                if (z2 && haaVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(ljcVar);
                if (ljcVar2 == null) {
                    z3 = false;
                }
                haaVar.F = z3;
                if (z3 && haaVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(ljcVar2);
                haaVar.g(this.E, false);
            } else if (i4 == 6) {
                y9a y9aVar = (y9a) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((p9a) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                y9aVar.w = p9aVar.e;
                y9aVar.f();
                y9aVar.setDivider(z3);
                y9aVar.c(p9aVar.j, false);
            } else if (i4 == -1) {
                int i7 = p9aVar.k;
                if (i7 < 0) {
                    i7 = (int) (ul.q.y * 0.3f);
                }
                view.setLayoutParams(new qe9(-1, i7));
            } else if (i4 == 7) {
                ((aaa) view).setLetter(p9aVar.f);
            } else if (i4 == 5) {
                try {
                    ((pab) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                w95 w95Var = (w95) view;
                if (TextUtils.equals(w95Var.getText(), p9aVar.f)) {
                    String str2 = p9aVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    w95Var.a(str2, p9aVar.l);
                } else {
                    w95Var.setText(yx3.p(p9aVar.f, w95Var.getTextView(), null));
                    if (!TextUtils.isEmpty(p9aVar.g)) {
                        String str3 = p9aVar.g;
                        vpb vpbVar = p9aVar.l;
                        gj gjVar = w95Var.b;
                        gjVar.c(str3, false, true);
                        gjVar.setOnClickListener(vpbVar);
                        gjVar.setVisibility(0);
                    }
                }
                this.w = w95Var;
            } else if (i4 == 9) {
                ksb ksbVar = (ksb) view;
                ksbVar.g(svb.v6, svb.u6);
                ksbVar.o(p9aVar.i, p9aVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != p9aVar.p) {
                    ul.D2(p9aVar.p);
                    frameLayout.addView(p9aVar.p, n0f.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View w95Var;
        haa haaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            haaVar = view;
        } else if (i == 3) {
            haaVar = new haa(this.e, this.x, this.y, this.d, this.s);
        } else {
            nvb nvbVar = this.d;
            if (i == 5) {
                pab pabVar = new pab(context, null, 1, nvbVar);
                pabVar.d.setText(fg6.M0(2131747846, null));
                pabVar.e.setText(fg6.M0(2131745480, null));
                pabVar.a.setTranslationY(ul.M(24.0f));
                haaVar = pabVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    w95Var = new aaa(context, nvbVar);
                    w95Var.setTag(-33024);
                    if (z) {
                        w95Var.setBackground(null);
                    }
                } else if (i == 6) {
                    w95Var = new y9a(context, nvbVar);
                    w95Var.setTag(-33024);
                    if (z) {
                        w95Var.setBackground(null);
                    }
                } else if (i == 8) {
                    w95Var = new w95(context, nvbVar);
                    w95Var.setTag(-33024);
                    if (z) {
                        w95Var.setBackground(null);
                    }
                } else if (i == 9) {
                    ksb ksbVar = new ksb(context, nvbVar);
                    ksbVar.n = (byte) 16;
                    ksbVar.x = 19;
                    haaVar = ksbVar;
                } else if (i == 10) {
                    haaVar = new FrameLayout(context);
                } else {
                    haaVar = new View(context);
                }
                haaVar = w95Var;
            }
        }
        return new ef9(haaVar);
    }

    @Override
    public final void y(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof haa) {
            ((haa) view).g(this.E, false);
        }
    }
}
