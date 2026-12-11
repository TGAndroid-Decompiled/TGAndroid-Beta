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
public final class daa extends na {
    public final ewb d;
    public final Context e;
    public ye9 f;
    public ArrayList n;
    public boolean s;
    public ab5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public daa(ewb ewbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = ewbVar;
        ox9 ox9Var = new ox9(this, (byte) 3);
        zk7 a0 = zk7.a0(djc.t0);
        a0.a.b(new d40(a0, ox9Var, (byte) 9));
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = li7.s1(djc.t0).N0(chat.id);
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
            return ((caa) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            caa caaVar = (caa) arrayList.get(i);
            int i4 = zf9Var.f;
            View view = zf9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                vaa vaaVar = (vaa) view;
                caaVar.getClass();
                TLRPC.User user = caaVar.c;
                if (user != null) {
                    vaaVar.setUser(user);
                    String str = caaVar.g;
                    if (str != null) {
                        vaaVar.setSubtitle(str);
                        hxb.W(vaaVar.e, jwb.r5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = caaVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            vaaVar.setUser(djc.h(djc.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            vaaVar.setUser(li7.s1(djc.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(inputPeer.chat_id));
                            vaaVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = li7.s1(djc.t0).M0(Long.valueOf(inputPeer.channel_id));
                            vaaVar.h(F(M02), M02);
                        }
                    }
                }
                vaaVar.c(caaVar.j, false);
                vaaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((caa) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                vaaVar.setDivider(z);
                if (i6 < this.n.size() && ((caa) this.n.get(i6)).a == 7) {
                    vaaVar.setDivider(false);
                }
                vaaVar.setOptions(caaVar.m);
                ujc ujcVar = caaVar.n;
                ujc ujcVar2 = caaVar.o;
                ImageView imageView = vaaVar.G;
                ImageView imageView2 = vaaVar.E;
                if (ujcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vaaVar.y = z2;
                if (z2 && vaaVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(ujcVar);
                if (ujcVar2 == null) {
                    z3 = false;
                }
                vaaVar.F = z3;
                if (z3 && vaaVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(ujcVar2);
                vaaVar.g(this.E, false);
            } else if (i4 == 6) {
                laa laaVar = (laa) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((caa) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                laaVar.w = caaVar.e;
                laaVar.f();
                laaVar.setDivider(z3);
                laaVar.c(caaVar.j, false);
            } else if (i4 == -1) {
                int i7 = caaVar.k;
                if (i7 < 0) {
                    i7 = (int) (am.q.y * 0.3f);
                }
                view.setLayoutParams(new lf9(-1, i7));
            } else if (i4 == 7) {
                ((naa) view).setLetter(caaVar.f);
            } else if (i4 == 5) {
                try {
                    ((gbb) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                ab5 ab5Var = (ab5) view;
                if (TextUtils.equals(ab5Var.getText(), caaVar.f)) {
                    String str2 = caaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    ab5Var.a(str2, caaVar.l);
                } else {
                    ab5Var.setText(ay3.p(caaVar.f, ab5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(caaVar.g)) {
                        String str3 = caaVar.g;
                        tib tibVar = caaVar.l;
                        lj ljVar = ab5Var.b;
                        ljVar.c(str3, false, true);
                        ljVar.setOnClickListener(tibVar);
                        ljVar.setVisibility(0);
                    }
                }
                this.w = ab5Var;
            } else if (i4 == 9) {
                btb btbVar = (btb) view;
                btbVar.g(jwb.v6, jwb.u6);
                btbVar.o(caaVar.i, caaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != caaVar.p) {
                    am.E2(caaVar.p);
                    frameLayout.addView(caaVar.p, b1f.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View ab5Var;
        vaa vaaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            vaaVar = view;
        } else if (i == 3) {
            vaaVar = new vaa(this.e, this.x, this.y, this.d, this.s);
        } else {
            ewb ewbVar = this.d;
            if (i == 5) {
                gbb gbbVar = new gbb(context, null, 1, ewbVar);
                gbbVar.d.setText(jh6.M0(2131747829, null));
                gbbVar.e.setText(jh6.M0(2131745463, null));
                gbbVar.a.setTranslationY(am.M(24.0f));
                vaaVar = gbbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    ab5Var = new naa(context, ewbVar);
                    ab5Var.setTag(-33024);
                    if (z) {
                        ab5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    ab5Var = new laa(context, ewbVar);
                    ab5Var.setTag(-33024);
                    if (z) {
                        ab5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    ab5Var = new ab5(context, ewbVar);
                    ab5Var.setTag(-33024);
                    if (z) {
                        ab5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    btb btbVar = new btb(context, ewbVar);
                    btbVar.n = (byte) 16;
                    btbVar.y = 19;
                    vaaVar = btbVar;
                } else if (i == 10) {
                    vaaVar = new FrameLayout(context);
                } else {
                    vaaVar = new View(context);
                }
                vaaVar = ab5Var;
            }
        }
        return new zf9(vaaVar);
    }

    @Override
    public final void y(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof vaa) {
            ((vaa) view).g(this.E, false);
        }
    }
}
