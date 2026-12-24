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
public final class ala extends oa {
    public final h8c d;
    public final Context e;
    public uo9 f;
    public ArrayList n;
    public boolean s;
    public vh5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public ala(h8c h8cVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = h8cVar;
        fz9 fz9Var = new fz9(this, (byte) 4);
        et7 a0 = et7.a0(hwc.w0);
        a0.a.b(new a30(a0, fz9Var, (byte) 11));
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull O0 = pq7.v1(hwc.w0).O0(chat.id);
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
            return ((zka) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            zka zkaVar = (zka) arrayList.get(i);
            int i4 = vp9Var.f;
            View view = vp9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                rla rlaVar = (rla) view;
                zkaVar.getClass();
                TLRPC.User user = zkaVar.c;
                if (user != null) {
                    rlaVar.setUser(user);
                    String str = zkaVar.g;
                    if (str != null) {
                        rlaVar.setSubtitle(str);
                        n9c.W(rlaVar.e, l8c.l5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = zkaVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            rlaVar.setUser(hwc.h(hwc.w0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            rlaVar.setUser(pq7.v1(hwc.w0).a2(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(inputPeer.chat_id));
                            rlaVar.h(F(N0), N0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat N02 = pq7.v1(hwc.w0).N0(Long.valueOf(inputPeer.channel_id));
                            rlaVar.h(F(N02), N02);
                        }
                    }
                }
                rlaVar.c(zkaVar.j, false);
                rlaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((zka) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                rlaVar.setDivider(z);
                if (i6 < this.n.size() && ((zka) this.n.get(i6)).a == 7) {
                    rlaVar.setDivider(false);
                }
                rlaVar.setOptions(zkaVar.m);
                xwc xwcVar = zkaVar.n;
                xwc xwcVar2 = zkaVar.o;
                ImageView imageView = rlaVar.J;
                ImageView imageView2 = rlaVar.H;
                if (xwcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rlaVar.y = z2;
                if (z2 && rlaVar.K) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(xwcVar);
                if (xwcVar2 == null) {
                    z3 = false;
                }
                rlaVar.I = z3;
                if (z3 && rlaVar.K) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(xwcVar2);
                rlaVar.g(this.H, false);
            } else if (i4 == 6) {
                ila ilaVar = (ila) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((zka) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                ilaVar.w = zkaVar.e;
                ilaVar.f();
                ilaVar.setDivider(z3);
                ilaVar.c(zkaVar.j, false);
            } else if (i4 == -1) {
                int i7 = zkaVar.k;
                if (i7 < 0) {
                    i7 = (int) (cn.q.y * 0.3f);
                }
                view.setLayoutParams(new hp9(-1, i7));
            } else if (i4 == 7) {
                ((kla) view).setLetter(zkaVar.f);
            } else if (i4 == 5) {
                try {
                    ((omb) view).b.getImageReceiver().v0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                vh5 vh5Var = (vh5) view;
                if (TextUtils.equals(vh5Var.getText(), zkaVar.f)) {
                    String str2 = zkaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    vh5Var.a(str2, zkaVar.l);
                } else {
                    vh5Var.setText(u24.q(zkaVar.f, vh5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(zkaVar.g)) {
                        String str3 = zkaVar.g;
                        o2c o2cVar = zkaVar.l;
                        nk nkVar = vh5Var.b;
                        nkVar.c(str3, false, true);
                        nkVar.setOnClickListener(o2cVar);
                        nkVar.setVisibility(0);
                    }
                }
                this.w = vh5Var;
            } else if (i4 == 9) {
                c5c c5cVar = (c5c) view;
                c5cVar.g(l8c.p6, l8c.o6);
                c5cVar.o(zkaVar.i, zkaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != zkaVar.p) {
                    cn.F2(zkaVar.p);
                    frameLayout.addView(zkaVar.p, mgf.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View vh5Var;
        rla rlaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            rlaVar = view;
        } else if (i == 3) {
            rlaVar = new rla(this.e, this.x, this.y, this.d, this.s);
        } else {
            h8c h8cVar = this.d;
            if (i == 5) {
                omb ombVar = new omb(context, null, 1, h8cVar);
                ombVar.d.setText(xo6.M0(2131747733, null));
                ombVar.e.setText(xo6.M0(2131745366, null));
                ombVar.a.setTranslationY(cn.M(24.0f));
                rlaVar = ombVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    vh5Var = new kla(context, h8cVar);
                    vh5Var.setTag(-33024);
                    if (z) {
                        vh5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    vh5Var = new ila(context, h8cVar);
                    vh5Var.setTag(-33024);
                    if (z) {
                        vh5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    vh5Var = new vh5(context, h8cVar);
                    vh5Var.setTag(-33024);
                    if (z) {
                        vh5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    c5c c5cVar = new c5c(context, h8cVar);
                    c5cVar.n = (byte) 16;
                    c5cVar.y = 19;
                    rlaVar = c5cVar;
                } else if (i == 10) {
                    rlaVar = new FrameLayout(context);
                } else {
                    rlaVar = new View(context);
                }
                rlaVar = vh5Var;
            }
        }
        return new vp9(rlaVar);
    }

    @Override
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof rla) {
            ((rla) view).g(this.H, false);
        }
    }
}
