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
public final class i7a extends ka {
    public final ysb d;
    public final Context e;
    public tb9 f;
    public ArrayList n;
    public boolean s;
    public n85 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public i7a(ysb ysbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = ysbVar;
        km9 km9Var = new km9(this, (byte) 4);
        vi7 a0 = vi7.a0(bgc.t0);
        a0.a.c(new j30(a0, km9Var, (byte) 8));
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = fg7.s1(bgc.t0).N0(chat.id);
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
            return ((h7a) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            h7a h7aVar = (h7a) arrayList.get(i);
            int i4 = yc9Var.f;
            View view = yc9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                z7a z7aVar = (z7a) view;
                h7aVar.getClass();
                TLRPC.User user = h7aVar.c;
                if (user != null) {
                    z7aVar.setUser(user);
                    String str = h7aVar.g;
                    if (str != null) {
                        z7aVar.setSubtitle(str);
                        aub.W(z7aVar.e, ctb.r5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = h7aVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            z7aVar.setUser(bgc.h(bgc.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            z7aVar.setUser(fg7.s1(bgc.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = fg7.s1(bgc.t0).M0(Long.valueOf(inputPeer.chat_id));
                            z7aVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = fg7.s1(bgc.t0).M0(Long.valueOf(inputPeer.channel_id));
                            z7aVar.h(F(M02), M02);
                        }
                    }
                }
                z7aVar.c(h7aVar.j, false);
                z7aVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((h7a) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                z7aVar.setDivider(z);
                if (i6 < this.n.size() && ((h7a) this.n.get(i6)).a == 7) {
                    z7aVar.setDivider(false);
                }
                z7aVar.setOptions(h7aVar.m);
                rgc rgcVar = h7aVar.n;
                rgc rgcVar2 = h7aVar.o;
                ImageView imageView = z7aVar.G;
                ImageView imageView2 = z7aVar.E;
                if (rgcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z7aVar.y = z2;
                if (z2 && z7aVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(rgcVar);
                if (rgcVar2 == null) {
                    z3 = false;
                }
                z7aVar.F = z3;
                if (z3 && z7aVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(rgcVar2);
                z7aVar.g(this.E, false);
            } else if (i4 == 6) {
                q7a q7aVar = (q7a) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((h7a) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                q7aVar.w = h7aVar.e;
                q7aVar.f();
                q7aVar.setDivider(z3);
                q7aVar.c(h7aVar.j, false);
            } else if (i4 == -1) {
                int i7 = h7aVar.k;
                if (i7 < 0) {
                    i7 = (int) (gl.q.y * 0.3f);
                }
                view.setLayoutParams(new kc9(-1, i7));
            } else if (i4 == 7) {
                ((s7a) view).setLetter(h7aVar.f);
            } else if (i4 == 5) {
                try {
                    ((z7b) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                n85 n85Var = (n85) view;
                if (TextUtils.equals(n85Var.getText(), h7aVar.f)) {
                    String str2 = h7aVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    n85Var.a(str2, h7aVar.l);
                } else {
                    n85Var.setText(zw3.p(h7aVar.f, n85Var.getTextView(), null));
                    if (!TextUtils.isEmpty(h7aVar.g)) {
                        String str3 = h7aVar.g;
                        gnb gnbVar = h7aVar.l;
                        ri riVar = n85Var.b;
                        riVar.c(str3, false, true);
                        riVar.setOnClickListener(gnbVar);
                        riVar.setVisibility(0);
                    }
                }
                this.w = n85Var;
            } else if (i4 == 9) {
                vpb vpbVar = (vpb) view;
                vpbVar.g(ctb.v6, ctb.u6);
                vpbVar.o(h7aVar.i, h7aVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != h7aVar.p) {
                    gl.C2(h7aVar.p);
                    frameLayout.addView(h7aVar.p, uxe.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View n85Var;
        z7a z7aVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            z7aVar = view;
        } else if (i == 3) {
            z7aVar = new z7a(this.e, this.x, this.y, this.d, this.s);
        } else {
            ysb ysbVar = this.d;
            if (i == 5) {
                z7b z7bVar = new z7b(context, null, 1, ysbVar);
                z7bVar.d.setText(ve6.M0(2131747890, null));
                z7bVar.e.setText(ve6.M0(2131745527, null));
                z7bVar.a.setTranslationY(gl.M(24.0f));
                z7aVar = z7bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    n85Var = new s7a(context, ysbVar);
                    n85Var.setTag(-33024);
                    if (z) {
                        n85Var.setBackground(null);
                    }
                } else if (i == 6) {
                    n85Var = new q7a(context, ysbVar);
                    n85Var.setTag(-33024);
                    if (z) {
                        n85Var.setBackground(null);
                    }
                } else if (i == 8) {
                    n85Var = new n85(context, ysbVar);
                    n85Var.setTag(-33024);
                    if (z) {
                        n85Var.setBackground(null);
                    }
                } else if (i == 9) {
                    vpb vpbVar = new vpb(context, ysbVar);
                    vpbVar.n = (byte) 16;
                    vpbVar.x = 19;
                    z7aVar = vpbVar;
                } else if (i == 10) {
                    z7aVar = new FrameLayout(context);
                } else {
                    z7aVar = new View(context);
                }
                z7aVar = n85Var;
            }
        }
        return new yc9(z7aVar);
    }

    @Override
    public final void y(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof z7a) {
            ((z7a) view).g(this.E, false);
        }
    }
}
