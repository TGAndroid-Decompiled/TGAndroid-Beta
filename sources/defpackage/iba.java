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
public final class iba extends oa {
    public final rxb d;
    public final Context e;
    public ag9 f;
    public ArrayList n;
    public boolean s;
    public sb5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public iba(rxb rxbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = rxbVar;
        kq9 kq9Var = new kq9(this, (byte) 4);
        wl7 a0 = wl7.a0(wkc.t0);
        a0.a.b(new d40(a0, kq9Var, (byte) 9));
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ij7.s1(wkc.t0).N0(chat.id);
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
            return ((hba) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            hba hbaVar = (hba) arrayList.get(i);
            int i4 = bh9Var.f;
            View view = bh9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                zba zbaVar = (zba) view;
                hbaVar.getClass();
                TLRPC.User user = hbaVar.c;
                if (user != null) {
                    zbaVar.setUser(user);
                    String str = hbaVar.g;
                    if (str != null) {
                        zbaVar.setSubtitle(str);
                        xyb.W(zbaVar.e, vxb.l5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = hbaVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            zbaVar.setUser(wkc.h(wkc.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            zbaVar.setUser(ij7.s1(wkc.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = ij7.s1(wkc.t0).M0(Long.valueOf(inputPeer.chat_id));
                            zbaVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = ij7.s1(wkc.t0).M0(Long.valueOf(inputPeer.channel_id));
                            zbaVar.h(F(M02), M02);
                        }
                    }
                }
                zbaVar.c(hbaVar.j, false);
                zbaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((hba) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                zbaVar.setDivider(z);
                if (i6 < this.n.size() && ((hba) this.n.get(i6)).a == 7) {
                    zbaVar.setDivider(false);
                }
                zbaVar.setOptions(hbaVar.m);
                nlc nlcVar = hbaVar.n;
                nlc nlcVar2 = hbaVar.o;
                ImageView imageView = zbaVar.G;
                ImageView imageView2 = zbaVar.E;
                if (nlcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zbaVar.y = z2;
                if (z2 && zbaVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(nlcVar);
                if (nlcVar2 == null) {
                    z3 = false;
                }
                zbaVar.F = z3;
                if (z3 && zbaVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(nlcVar2);
                zbaVar.g(this.E, false);
            } else if (i4 == 6) {
                qba qbaVar = (qba) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((hba) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                qbaVar.w = hbaVar.e;
                qbaVar.f();
                qbaVar.setDivider(z3);
                qbaVar.c(hbaVar.j, false);
            } else if (i4 == -1) {
                int i7 = hbaVar.k;
                if (i7 < 0) {
                    i7 = (int) (bm.q.y * 0.3f);
                }
                view.setLayoutParams(new ng9(-1, i7));
            } else if (i4 == 7) {
                ((sba) view).setLetter(hbaVar.f);
            } else if (i4 == 5) {
                try {
                    ((tcb) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                sb5 sb5Var = (sb5) view;
                if (TextUtils.equals(sb5Var.getText(), hbaVar.f)) {
                    String str2 = hbaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb5Var.a(str2, hbaVar.l);
                } else {
                    sb5Var.setText(oy3.q(hbaVar.f, sb5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(hbaVar.g)) {
                        String str3 = hbaVar.g;
                        yrb yrbVar = hbaVar.l;
                        mj mjVar = sb5Var.b;
                        mjVar.c(str3, false, true);
                        mjVar.setOnClickListener(yrbVar);
                        mjVar.setVisibility(0);
                    }
                }
                this.w = sb5Var;
            } else if (i4 == 9) {
                pub pubVar = (pub) view;
                pubVar.g(vxb.p6, vxb.o6);
                pubVar.o(hbaVar.i, hbaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != hbaVar.p) {
                    bm.E2(hbaVar.p);
                    frameLayout.addView(hbaVar.p, x2f.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View sb5Var;
        zba zbaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            zbaVar = view;
        } else if (i == 3) {
            zbaVar = new zba(this.e, this.x, this.y, this.d, this.s);
        } else {
            rxb rxbVar = this.d;
            if (i == 5) {
                tcb tcbVar = new tcb(context, null, 1, rxbVar);
                tcbVar.d.setText(fi6.M0(2131747813, null));
                tcbVar.e.setText(fi6.M0(2131745447, null));
                tcbVar.a.setTranslationY(bm.M(24.0f));
                zbaVar = tcbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    sb5Var = new sba(context, rxbVar);
                    sb5Var.setTag(-33024);
                    if (z) {
                        sb5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    sb5Var = new qba(context, rxbVar);
                    sb5Var.setTag(-33024);
                    if (z) {
                        sb5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    sb5Var = new sb5(context, rxbVar);
                    sb5Var.setTag(-33024);
                    if (z) {
                        sb5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    pub pubVar = new pub(context, rxbVar);
                    pubVar.n = (byte) 16;
                    pubVar.y = 19;
                    zbaVar = pubVar;
                } else if (i == 10) {
                    zbaVar = new FrameLayout(context);
                } else {
                    zbaVar = new View(context);
                }
                zbaVar = sb5Var;
            }
        }
        return new bh9(zbaVar);
    }

    @Override
    public final void y(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof zba) {
            ((zba) view).g(this.E, false);
        }
    }
}
