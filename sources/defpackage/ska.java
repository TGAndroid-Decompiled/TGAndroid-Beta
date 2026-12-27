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
public final class ska extends oa {
    public final krd d;
    public final Context e;
    public oo9 f;
    public ArrayList n;
    public boolean s;
    public mh5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public ska(krd krdVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = krdVar;
        rx9 rx9Var = new rx9(this, (byte) 5);
        at7 b0 = at7.b0(mfe.w0);
        b0.a.b(new y20(b0, rx9Var, (byte) 11));
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = kq7.w1(mfe.w0).P0(chat.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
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
            return ((rka) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            rka rkaVar = (rka) arrayList.get(i);
            int i4 = pp9Var.f;
            View view = pp9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                jla jlaVar = (jla) view;
                rkaVar.getClass();
                TLRPC.User user = rkaVar.c;
                if (user != null) {
                    jlaVar.setUser(user);
                    String str = rkaVar.g;
                    if (str != null) {
                        jlaVar.setSubtitle(str);
                        qsd.W(jlaVar.e, ord.l5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = rkaVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            jlaVar.setUser(mfe.h(mfe.w0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            jlaVar.setUser(kq7.w1(mfe.w0).b2(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(inputPeer.chat_id));
                            jlaVar.h(F(O0), O0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat O02 = kq7.w1(mfe.w0).O0(Long.valueOf(inputPeer.channel_id));
                            jlaVar.h(F(O02), O02);
                        }
                    }
                }
                jlaVar.c(rkaVar.j, false);
                jlaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((rka) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                jlaVar.setDivider(z);
                if (i6 < this.n.size() && ((rka) this.n.get(i6)).a == 7) {
                    jlaVar.setDivider(false);
                }
                jlaVar.setOptions(rkaVar.m);
                cge cgeVar = rkaVar.n;
                cge cgeVar2 = rkaVar.o;
                ImageView imageView = jlaVar.J;
                ImageView imageView2 = jlaVar.H;
                if (cgeVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jlaVar.y = z2;
                if (z2 && jlaVar.K) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(cgeVar);
                if (cgeVar2 == null) {
                    z3 = false;
                }
                jlaVar.I = z3;
                if (z3 && jlaVar.K) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(cgeVar2);
                jlaVar.g(this.H, false);
            } else if (i4 == 6) {
                ala alaVar = (ala) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((rka) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                alaVar.w = rkaVar.e;
                alaVar.f();
                alaVar.setDivider(z3);
                alaVar.c(rkaVar.j, false);
            } else if (i4 == -1) {
                int i7 = rkaVar.k;
                if (i7 < 0) {
                    i7 = (int) (an.q.y * 0.3f);
                }
                view.setLayoutParams(new bp9(-1, i7));
            } else if (i4 == 7) {
                ((cla) view).setLetter(rkaVar.f);
            } else if (i4 == 5) {
                try {
                    ((hmb) view).b.getImageReceiver().v0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                mh5 mh5Var = (mh5) view;
                if (TextUtils.equals(mh5Var.getText(), rkaVar.f)) {
                    String str2 = rkaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    mh5Var.a(str2, rkaVar.l);
                } else {
                    mh5Var.setText(p24.q(rkaVar.f, mh5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(rkaVar.g)) {
                        String str3 = rkaVar.g;
                        tld tldVar = rkaVar.l;
                        mk mkVar = mh5Var.b;
                        mkVar.c(str3, false, true);
                        mkVar.setOnClickListener(tldVar);
                        mkVar.setVisibility(0);
                    }
                }
                this.w = mh5Var;
            } else if (i4 == 9) {
                hod hodVar = (hod) view;
                hodVar.g(ord.p6, ord.o6);
                hodVar.o(rkaVar.i, rkaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != rkaVar.p) {
                    an.F2(rkaVar.p);
                    frameLayout.addView(rkaVar.p, tzg.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View mh5Var;
        jla jlaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            jlaVar = view;
        } else if (i == 3) {
            jlaVar = new jla(this.e, this.x, this.y, this.d, this.s);
        } else {
            krd krdVar = this.d;
            if (i == 5) {
                hmb hmbVar = new hmb(context, null, 1, krdVar);
                hmbVar.d.setText(qo6.M0(2131747736, null));
                hmbVar.e.setText(qo6.M0(2131745369, null));
                hmbVar.a.setTranslationY(an.M(24.0f));
                jlaVar = hmbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    mh5Var = new cla(context, krdVar);
                    mh5Var.setTag(-33024);
                    if (z) {
                        mh5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    mh5Var = new ala(context, krdVar);
                    mh5Var.setTag(-33024);
                    if (z) {
                        mh5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    mh5Var = new mh5(context, krdVar);
                    mh5Var.setTag(-33024);
                    if (z) {
                        mh5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    hod hodVar = new hod(context, krdVar);
                    hodVar.n = (byte) 16;
                    hodVar.y = 19;
                    jlaVar = hodVar;
                } else if (i == 10) {
                    jlaVar = new FrameLayout(context);
                } else {
                    jlaVar = new View(context);
                }
                jlaVar = mh5Var;
            }
        }
        return new pp9(jlaVar);
    }

    @Override
    public final void y(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof jla) {
            ((jla) view).g(this.H, false);
        }
    }
}
