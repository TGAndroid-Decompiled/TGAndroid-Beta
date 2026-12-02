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
public final class j7a extends ka {
    public final atb d;
    public final Context e;
    public ub9 f;
    public ArrayList n;
    public boolean s;
    public m85 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public j7a(atb atbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = atbVar;
        lm9 lm9Var = new lm9(this, (byte) 4);
        vi7 a0 = vi7.a0(dgc.t0);
        a0.a.c(new j30(a0, lm9Var, (byte) 8));
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = fg7.s1(dgc.t0).N0(chat.id);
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
            return ((i7a) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            i7a i7aVar = (i7a) arrayList.get(i);
            int i4 = zc9Var.f;
            View view = zc9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                a8a a8aVar = (a8a) view;
                i7aVar.getClass();
                TLRPC.User user = i7aVar.c;
                if (user != null) {
                    a8aVar.setUser(user);
                    String str = i7aVar.g;
                    if (str != null) {
                        a8aVar.setSubtitle(str);
                        cub.W(a8aVar.e, etb.r5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = i7aVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            a8aVar.setUser(dgc.h(dgc.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            a8aVar.setUser(fg7.s1(dgc.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = fg7.s1(dgc.t0).M0(Long.valueOf(inputPeer.chat_id));
                            a8aVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = fg7.s1(dgc.t0).M0(Long.valueOf(inputPeer.channel_id));
                            a8aVar.h(F(M02), M02);
                        }
                    }
                }
                a8aVar.c(i7aVar.j, false);
                a8aVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((i7a) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                a8aVar.setDivider(z);
                if (i6 < this.n.size() && ((i7a) this.n.get(i6)).a == 7) {
                    a8aVar.setDivider(false);
                }
                a8aVar.setOptions(i7aVar.m);
                ugc ugcVar = i7aVar.n;
                ugc ugcVar2 = i7aVar.o;
                ImageView imageView = a8aVar.G;
                ImageView imageView2 = a8aVar.E;
                if (ugcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a8aVar.y = z2;
                if (z2 && a8aVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(ugcVar);
                if (ugcVar2 == null) {
                    z3 = false;
                }
                a8aVar.F = z3;
                if (z3 && a8aVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(ugcVar2);
                a8aVar.g(this.E, false);
            } else if (i4 == 6) {
                r7a r7aVar = (r7a) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((i7a) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                r7aVar.w = i7aVar.e;
                r7aVar.f();
                r7aVar.setDivider(z3);
                r7aVar.c(i7aVar.j, false);
            } else if (i4 == -1) {
                int i7 = i7aVar.k;
                if (i7 < 0) {
                    i7 = (int) (gl.q.y * 0.3f);
                }
                view.setLayoutParams(new lc9(-1, i7));
            } else if (i4 == 7) {
                ((t7a) view).setLetter(i7aVar.f);
            } else if (i4 == 5) {
                try {
                    ((a8b) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                m85 m85Var = (m85) view;
                if (TextUtils.equals(m85Var.getText(), i7aVar.f)) {
                    String str2 = i7aVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    m85Var.a(str2, i7aVar.l);
                } else {
                    m85Var.setText(yw3.p(i7aVar.f, m85Var.getTextView(), null));
                    if (!TextUtils.isEmpty(i7aVar.g)) {
                        String str3 = i7aVar.g;
                        hnb hnbVar = i7aVar.l;
                        ri riVar = m85Var.b;
                        riVar.c(str3, false, true);
                        riVar.setOnClickListener(hnbVar);
                        riVar.setVisibility(0);
                    }
                }
                this.w = m85Var;
            } else if (i4 == 9) {
                xpb xpbVar = (xpb) view;
                xpbVar.g(etb.v6, etb.u6);
                xpbVar.o(i7aVar.i, i7aVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != i7aVar.p) {
                    gl.C2(i7aVar.p);
                    frameLayout.addView(i7aVar.p, vxe.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View m85Var;
        a8a a8aVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            a8aVar = view;
        } else if (i == 3) {
            a8aVar = new a8a(this.e, this.x, this.y, this.d, this.s);
        } else {
            atb atbVar = this.d;
            if (i == 5) {
                a8b a8bVar = new a8b(context, null, 1, atbVar);
                a8bVar.d.setText(ue6.M0(2131747885, null));
                a8bVar.e.setText(ue6.M0(2131745522, null));
                a8bVar.a.setTranslationY(gl.M(24.0f));
                a8aVar = a8bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    m85Var = new t7a(context, atbVar);
                    m85Var.setTag(-33024);
                    if (z) {
                        m85Var.setBackground(null);
                    }
                } else if (i == 6) {
                    m85Var = new r7a(context, atbVar);
                    m85Var.setTag(-33024);
                    if (z) {
                        m85Var.setBackground(null);
                    }
                } else if (i == 8) {
                    m85Var = new m85(context, atbVar);
                    m85Var.setTag(-33024);
                    if (z) {
                        m85Var.setBackground(null);
                    }
                } else if (i == 9) {
                    xpb xpbVar = new xpb(context, atbVar);
                    xpbVar.n = (byte) 16;
                    xpbVar.x = 19;
                    a8aVar = xpbVar;
                } else if (i == 10) {
                    a8aVar = new FrameLayout(context);
                } else {
                    a8aVar = new View(context);
                }
                a8aVar = m85Var;
            }
        }
        return new zc9(a8aVar);
    }

    @Override
    public final void y(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof a8a) {
            ((a8a) view).g(this.E, false);
        }
    }
}
