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
public final class hja extends oa {
    public final f6c d;
    public final Context e;
    public bn9 f;
    public ArrayList n;
    public boolean s;
    public og5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public hja(f6c f6cVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = f6cVar;
        nx9 nx9Var = new nx9(this, (byte) 4);
        sr7 a0 = sr7.a0(ztc.w0);
        a0.a.b(new n40(a0, nx9Var, (byte) 10));
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ep7.s1(ztc.w0).N0(chat.id);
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
            return ((gja) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            gja gjaVar = (gja) arrayList.get(i);
            int i4 = co9Var.f;
            View view = co9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                yja yjaVar = (yja) view;
                gjaVar.getClass();
                TLRPC.User user = gjaVar.c;
                if (user != null) {
                    yjaVar.setUser(user);
                    String str = gjaVar.g;
                    if (str != null) {
                        yjaVar.setSubtitle(str);
                        m7c.W(yjaVar.e, j6c.l5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = gjaVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            yjaVar.setUser(ztc.h(ztc.w0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            yjaVar.setUser(ep7.s1(ztc.w0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(inputPeer.chat_id));
                            yjaVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = ep7.s1(ztc.w0).M0(Long.valueOf(inputPeer.channel_id));
                            yjaVar.h(F(M02), M02);
                        }
                    }
                }
                yjaVar.c(gjaVar.j, false);
                yjaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((gja) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                yjaVar.setDivider(z);
                if (i6 < this.n.size() && ((gja) this.n.get(i6)).a == 7) {
                    yjaVar.setDivider(false);
                }
                yjaVar.setOptions(gjaVar.m);
                puc pucVar = gjaVar.n;
                puc pucVar2 = gjaVar.o;
                ImageView imageView = yjaVar.J;
                ImageView imageView2 = yjaVar.H;
                if (pucVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yjaVar.y = z2;
                if (z2 && yjaVar.K) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(pucVar);
                if (pucVar2 == null) {
                    z3 = false;
                }
                yjaVar.I = z3;
                if (z3 && yjaVar.K) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(pucVar2);
                yjaVar.g(this.H, false);
            } else if (i4 == 6) {
                pja pjaVar = (pja) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((gja) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                pjaVar.w = gjaVar.e;
                pjaVar.f();
                pjaVar.setDivider(z3);
                pjaVar.c(gjaVar.j, false);
            } else if (i4 == -1) {
                int i7 = gjaVar.k;
                if (i7 < 0) {
                    i7 = (int) (cm.q.y * 0.3f);
                }
                view.setLayoutParams(new on9(-1, i7));
            } else if (i4 == 7) {
                ((rja) view).setLetter(gjaVar.f);
            } else if (i4 == 5) {
                try {
                    ((rkb) view).b.getImageReceiver().v0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                og5 og5Var = (og5) view;
                if (TextUtils.equals(og5Var.getText(), gjaVar.f)) {
                    String str2 = gjaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    og5Var.a(str2, gjaVar.l);
                } else {
                    og5Var.setText(m14.q(gjaVar.f, og5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(gjaVar.g)) {
                        String str3 = gjaVar.g;
                        n0c n0cVar = gjaVar.l;
                        nj njVar = og5Var.b;
                        njVar.c(str3, false, true);
                        njVar.setOnClickListener(n0cVar);
                        njVar.setVisibility(0);
                    }
                }
                this.w = og5Var;
            } else if (i4 == 9) {
                b3c b3cVar = (b3c) view;
                b3cVar.g(j6c.p6, j6c.o6);
                b3cVar.o(gjaVar.i, gjaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != gjaVar.p) {
                    cm.E2(gjaVar.p);
                    frameLayout.addView(gjaVar.p, zdf.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View og5Var;
        yja yjaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            yjaVar = view;
        } else if (i == 3) {
            yjaVar = new yja(this.e, this.x, this.y, this.d, this.s);
        } else {
            f6c f6cVar = this.d;
            if (i == 5) {
                rkb rkbVar = new rkb(context, null, 1, f6cVar);
                rkbVar.d.setText(on6.M0(2131747777, null));
                rkbVar.e.setText(on6.M0(2131745411, null));
                rkbVar.a.setTranslationY(cm.M(24.0f));
                yjaVar = rkbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    og5Var = new rja(context, f6cVar);
                    og5Var.setTag(-33024);
                    if (z) {
                        og5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    og5Var = new pja(context, f6cVar);
                    og5Var.setTag(-33024);
                    if (z) {
                        og5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    og5Var = new og5(context, f6cVar);
                    og5Var.setTag(-33024);
                    if (z) {
                        og5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    b3c b3cVar = new b3c(context, f6cVar);
                    b3cVar.n = (byte) 16;
                    b3cVar.y = 19;
                    yjaVar = b3cVar;
                } else if (i == 10) {
                    yjaVar = new FrameLayout(context);
                } else {
                    yjaVar = new View(context);
                }
                yjaVar = og5Var;
            }
        }
        return new co9(yjaVar);
    }

    @Override
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof yja) {
            ((yja) view).g(this.H, false);
        }
    }
}
