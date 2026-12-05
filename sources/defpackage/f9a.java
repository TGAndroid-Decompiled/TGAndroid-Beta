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
public final class f9a extends la {
    public final hvb d;
    public final Context e;
    public td9 f;
    public ArrayList n;
    public boolean s;
    public q95 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public f9a(hvb hvbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = hvbVar;
        pw9 pw9Var = new pw9(this, (byte) 3);
        ak7 a0 = ak7.a0(nic.t0);
        a0.a.b(new x30(a0, pw9Var, (byte) 8));
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = kh7.s1(nic.t0).N0(chat.id);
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
            return ((e9a) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            e9a e9aVar = (e9a) arrayList.get(i);
            int i4 = ue9Var.f;
            View view = ue9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                w9a w9aVar = (w9a) view;
                e9aVar.getClass();
                TLRPC.User user = e9aVar.c;
                if (user != null) {
                    w9aVar.setUser(user);
                    String str = e9aVar.g;
                    if (str != null) {
                        w9aVar.setSubtitle(str);
                        jwb.W(w9aVar.e, lvb.r5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = e9aVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            w9aVar.setUser(nic.h(nic.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            w9aVar.setUser(kh7.s1(nic.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = kh7.s1(nic.t0).M0(Long.valueOf(inputPeer.chat_id));
                            w9aVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = kh7.s1(nic.t0).M0(Long.valueOf(inputPeer.channel_id));
                            w9aVar.h(F(M02), M02);
                        }
                    }
                }
                w9aVar.c(e9aVar.j, false);
                w9aVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((e9a) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                w9aVar.setDivider(z);
                if (i6 < this.n.size() && ((e9a) this.n.get(i6)).a == 7) {
                    w9aVar.setDivider(false);
                }
                w9aVar.setOptions(e9aVar.m);
                ejc ejcVar = e9aVar.n;
                ejc ejcVar2 = e9aVar.o;
                ImageView imageView = w9aVar.G;
                ImageView imageView2 = w9aVar.E;
                if (ejcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                w9aVar.y = z2;
                if (z2 && w9aVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(ejcVar);
                if (ejcVar2 == null) {
                    z3 = false;
                }
                w9aVar.F = z3;
                if (z3 && w9aVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(ejcVar2);
                w9aVar.g(this.E, false);
            } else if (i4 == 6) {
                n9a n9aVar = (n9a) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((e9a) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                n9aVar.w = e9aVar.e;
                n9aVar.f();
                n9aVar.setDivider(z3);
                n9aVar.c(e9aVar.j, false);
            } else if (i4 == -1) {
                int i7 = e9aVar.k;
                if (i7 < 0) {
                    i7 = (int) (pl.q.y * 0.3f);
                }
                view.setLayoutParams(new ge9(-1, i7));
            } else if (i4 == 7) {
                ((p9a) view).setLetter(e9aVar.f);
            } else if (i4 == 5) {
                try {
                    ((gab) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                q95 q95Var = (q95) view;
                if (TextUtils.equals(q95Var.getText(), e9aVar.f)) {
                    String str2 = e9aVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    q95Var.a(str2, e9aVar.l);
                } else {
                    q95Var.setText(ux3.p(e9aVar.f, q95Var.getTextView(), null));
                    if (!TextUtils.isEmpty(e9aVar.g)) {
                        String str3 = e9aVar.g;
                        npb npbVar = e9aVar.l;
                        aj ajVar = q95Var.b;
                        ajVar.c(str3, false, true);
                        ajVar.setOnClickListener(npbVar);
                        ajVar.setVisibility(0);
                    }
                }
                this.w = q95Var;
            } else if (i4 == 9) {
                dsb dsbVar = (dsb) view;
                dsbVar.g(lvb.v6, lvb.u6);
                dsbVar.o(e9aVar.i, e9aVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != e9aVar.p) {
                    pl.D2(e9aVar.p);
                    frameLayout.addView(e9aVar.p, j0f.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View q95Var;
        w9a w9aVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            w9aVar = view;
        } else if (i == 3) {
            w9aVar = new w9a(this.e, this.x, this.y, this.d, this.s);
        } else {
            hvb hvbVar = this.d;
            if (i == 5) {
                gab gabVar = new gab(context, null, 1, hvbVar);
                gabVar.d.setText(ag6.M0(2131747845, null));
                gabVar.e.setText(ag6.M0(2131745479, null));
                gabVar.a.setTranslationY(pl.M(24.0f));
                w9aVar = gabVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    q95Var = new p9a(context, hvbVar);
                    q95Var.setTag(-33024);
                    if (z) {
                        q95Var.setBackground(null);
                    }
                } else if (i == 6) {
                    q95Var = new n9a(context, hvbVar);
                    q95Var.setTag(-33024);
                    if (z) {
                        q95Var.setBackground(null);
                    }
                } else if (i == 8) {
                    q95Var = new q95(context, hvbVar);
                    q95Var.setTag(-33024);
                    if (z) {
                        q95Var.setBackground(null);
                    }
                } else if (i == 9) {
                    dsb dsbVar = new dsb(context, hvbVar);
                    dsbVar.n = (byte) 16;
                    dsbVar.x = 19;
                    w9aVar = dsbVar;
                } else if (i == 10) {
                    w9aVar = new FrameLayout(context);
                } else {
                    w9aVar = new View(context);
                }
                w9aVar = q95Var;
            }
        }
        return new ue9(w9aVar);
    }

    @Override
    public final void y(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof w9a) {
            ((w9a) view).g(this.E, false);
        }
    }
}
