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
public final class f7a extends ka {
    public final vsb d;
    public final Context e;
    public qb9 f;
    public ArrayList n;
    public boolean s;
    public m85 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public f7a(vsb vsbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = vsbVar;
        hm9 hm9Var = new hm9(this, (byte) 4);
        ui7 a0 = ui7.a0(yfc.t0);
        a0.a.c(new j30(a0, hm9Var, (byte) 8));
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = fg7.s1(yfc.t0).N0(chat.id);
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
            return ((e7a) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            e7a e7aVar = (e7a) arrayList.get(i);
            int i4 = vc9Var.f;
            View view = vc9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                w7a w7aVar = (w7a) view;
                e7aVar.getClass();
                TLRPC.User user = e7aVar.c;
                if (user != null) {
                    w7aVar.setUser(user);
                    String str = e7aVar.g;
                    if (str != null) {
                        w7aVar.setSubtitle(str);
                        xtb.W(w7aVar.e, zsb.r5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = e7aVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            w7aVar.setUser(yfc.h(yfc.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            w7aVar.setUser(fg7.s1(yfc.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = fg7.s1(yfc.t0).M0(Long.valueOf(inputPeer.chat_id));
                            w7aVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = fg7.s1(yfc.t0).M0(Long.valueOf(inputPeer.channel_id));
                            w7aVar.h(F(M02), M02);
                        }
                    }
                }
                w7aVar.c(e7aVar.j, false);
                w7aVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((e7a) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                w7aVar.setDivider(z);
                if (i6 < this.n.size() && ((e7a) this.n.get(i6)).a == 7) {
                    w7aVar.setDivider(false);
                }
                w7aVar.setOptions(e7aVar.m);
                ogc ogcVar = e7aVar.n;
                ogc ogcVar2 = e7aVar.o;
                ImageView imageView = w7aVar.G;
                ImageView imageView2 = w7aVar.E;
                if (ogcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                w7aVar.y = z2;
                if (z2 && w7aVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(ogcVar);
                if (ogcVar2 == null) {
                    z3 = false;
                }
                w7aVar.F = z3;
                if (z3 && w7aVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(ogcVar2);
                w7aVar.g(this.E, false);
            } else if (i4 == 6) {
                n7a n7aVar = (n7a) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((e7a) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                n7aVar.w = e7aVar.e;
                n7aVar.f();
                n7aVar.setDivider(z3);
                n7aVar.c(e7aVar.j, false);
            } else if (i4 == -1) {
                int i7 = e7aVar.k;
                if (i7 < 0) {
                    i7 = (int) (gl.q.y * 0.3f);
                }
                view.setLayoutParams(new hc9(-1, i7));
            } else if (i4 == 7) {
                ((p7a) view).setLetter(e7aVar.f);
            } else if (i4 == 5) {
                try {
                    ((w7b) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                m85 m85Var = (m85) view;
                if (TextUtils.equals(m85Var.getText(), e7aVar.f)) {
                    String str2 = e7aVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    m85Var.a(str2, e7aVar.l);
                } else {
                    m85Var.setText(yw3.p(e7aVar.f, m85Var.getTextView(), null));
                    if (!TextUtils.isEmpty(e7aVar.g)) {
                        String str3 = e7aVar.g;
                        dnb dnbVar = e7aVar.l;
                        ri riVar = m85Var.b;
                        riVar.c(str3, false, true);
                        riVar.setOnClickListener(dnbVar);
                        riVar.setVisibility(0);
                    }
                }
                this.w = m85Var;
            } else if (i4 == 9) {
                spb spbVar = (spb) view;
                spbVar.g(zsb.v6, zsb.u6);
                spbVar.o(e7aVar.i, e7aVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != e7aVar.p) {
                    gl.C2(e7aVar.p);
                    frameLayout.addView(e7aVar.p, rxe.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View m85Var;
        w7a w7aVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            w7aVar = view;
        } else if (i == 3) {
            w7aVar = new w7a(this.e, this.x, this.y, this.d, this.s);
        } else {
            vsb vsbVar = this.d;
            if (i == 5) {
                w7b w7bVar = new w7b(context, null, 1, vsbVar);
                w7bVar.d.setText(ue6.M0(2131747890, null));
                w7bVar.e.setText(ue6.M0(2131745527, null));
                w7bVar.a.setTranslationY(gl.M(24.0f));
                w7aVar = w7bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    m85Var = new p7a(context, vsbVar);
                    m85Var.setTag(-33024);
                    if (z) {
                        m85Var.setBackground(null);
                    }
                } else if (i == 6) {
                    m85Var = new n7a(context, vsbVar);
                    m85Var.setTag(-33024);
                    if (z) {
                        m85Var.setBackground(null);
                    }
                } else if (i == 8) {
                    m85Var = new m85(context, vsbVar);
                    m85Var.setTag(-33024);
                    if (z) {
                        m85Var.setBackground(null);
                    }
                } else if (i == 9) {
                    spb spbVar = new spb(context, vsbVar);
                    spbVar.n = (byte) 16;
                    spbVar.x = 19;
                    w7aVar = spbVar;
                } else if (i == 10) {
                    w7aVar = new FrameLayout(context);
                } else {
                    w7aVar = new View(context);
                }
                w7aVar = m85Var;
            }
        }
        return new vc9(w7aVar);
    }

    @Override
    public final void y(vc9 vc9Var) {
        View view = vc9Var.a;
        if (view instanceof w7a) {
            ((w7a) view).g(this.E, false);
        }
    }
}
