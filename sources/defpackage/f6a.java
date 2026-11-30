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
public final class f6a extends la {
    public final trb d;
    public final Context e;
    public ra9 f;
    public ArrayList n;
    public boolean s;
    public p75 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public f6a(trb trbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = trbVar;
        hl9 hl9Var = new hl9(this, (byte) 4);
        uh7 a0 = uh7.a0(wec.t0);
        a0.a.c(new z20(a0, hl9Var, (byte) 8));
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ef7.s1(wec.t0).N0(chat.id);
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
            return ((e6a) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            e6a e6aVar = (e6a) arrayList.get(i);
            int i4 = ub9Var.f;
            View view = ub9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                w6a w6aVar = (w6a) view;
                e6aVar.getClass();
                TLRPC.User user = e6aVar.c;
                if (user != null) {
                    w6aVar.setUser(user);
                    String str = e6aVar.g;
                    if (str != null) {
                        w6aVar.setSubtitle(str);
                        vsb.W(w6aVar.e, xrb.r5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = e6aVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            w6aVar.setUser(wec.h(wec.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            w6aVar.setUser(ef7.s1(wec.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(inputPeer.chat_id));
                            w6aVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = ef7.s1(wec.t0).M0(Long.valueOf(inputPeer.channel_id));
                            w6aVar.h(F(M02), M02);
                        }
                    }
                }
                w6aVar.c(e6aVar.j, false);
                w6aVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((e6a) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                w6aVar.setDivider(z);
                if (i6 < this.n.size() && ((e6a) this.n.get(i6)).a == 7) {
                    w6aVar.setDivider(false);
                }
                w6aVar.setOptions(e6aVar.m);
                mfc mfcVar = e6aVar.n;
                mfc mfcVar2 = e6aVar.o;
                ImageView imageView = w6aVar.G;
                ImageView imageView2 = w6aVar.E;
                if (mfcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                w6aVar.y = z2;
                if (z2 && w6aVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(mfcVar);
                if (mfcVar2 == null) {
                    z3 = false;
                }
                w6aVar.F = z3;
                if (z3 && w6aVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(mfcVar2);
                w6aVar.g(this.E, false);
            } else if (i4 == 6) {
                n6a n6aVar = (n6a) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((e6a) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                n6aVar.w = e6aVar.e;
                n6aVar.f();
                n6aVar.setDivider(z3);
                n6aVar.c(e6aVar.j, false);
            } else if (i4 == -1) {
                int i7 = e6aVar.k;
                if (i7 < 0) {
                    i7 = (int) (hl.q.y * 0.3f);
                }
                view.setLayoutParams(new gb9(-1, i7));
            } else if (i4 == 7) {
                ((p6a) view).setLetter(e6aVar.f);
            } else if (i4 == 5) {
                try {
                    ((u6b) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                p75 p75Var = (p75) view;
                if (TextUtils.equals(p75Var.getText(), e6aVar.f)) {
                    String str2 = e6aVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    p75Var.a(str2, e6aVar.l);
                } else {
                    p75Var.setText(bw3.p(e6aVar.f, p75Var.getTextView(), null));
                    if (!TextUtils.isEmpty(e6aVar.g)) {
                        String str3 = e6aVar.g;
                        anb anbVar = e6aVar.l;
                        si siVar = p75Var.b;
                        siVar.c(str3, false, true);
                        siVar.setOnClickListener(anbVar);
                        siVar.setVisibility(0);
                    }
                }
                this.w = p75Var;
            } else if (i4 == 9) {
                pob pobVar = (pob) view;
                pobVar.g(xrb.v6, xrb.u6);
                pobVar.o(e6aVar.i, e6aVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != e6aVar.p) {
                    hl.C2(e6aVar.p);
                    frameLayout.addView(e6aVar.p, rwe.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View p75Var;
        w6a w6aVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            w6aVar = view;
        } else if (i == 3) {
            w6aVar = new w6a(this.e, this.x, this.y, this.d, this.s);
        } else {
            trb trbVar = this.d;
            if (i == 5) {
                u6b u6bVar = new u6b(context, null, 1, trbVar);
                u6bVar.d.setText(xd6.M0(2131747890, null));
                u6bVar.e.setText(xd6.M0(2131745527, null));
                u6bVar.a.setTranslationY(hl.M(24.0f));
                w6aVar = u6bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    p75Var = new p6a(context, trbVar);
                    p75Var.setTag(-33024);
                    if (z) {
                        p75Var.setBackground(null);
                    }
                } else if (i == 6) {
                    p75Var = new n6a(context, trbVar);
                    p75Var.setTag(-33024);
                    if (z) {
                        p75Var.setBackground(null);
                    }
                } else if (i == 8) {
                    p75Var = new p75(context, trbVar);
                    p75Var.setTag(-33024);
                    if (z) {
                        p75Var.setBackground(null);
                    }
                } else if (i == 9) {
                    pob pobVar = new pob(context, trbVar);
                    pobVar.n = (byte) 16;
                    pobVar.x = 19;
                    w6aVar = pobVar;
                } else if (i == 10) {
                    w6aVar = new FrameLayout(context);
                } else {
                    w6aVar = new View(context);
                }
                w6aVar = p75Var;
            }
        }
        return new ub9(w6aVar);
    }

    @Override
    public final void y(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof w6a) {
            ((w6a) view).g(this.E, false);
        }
    }
}
