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
public final class mba extends oa {
    public final ayb d;
    public final Context e;
    public eg9 f;
    public ArrayList n;
    public boolean s;
    public vb5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public mba(ayb aybVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = aybVar;
        ip9 ip9Var = new ip9(this, (byte) 5);
        am7 a0 = am7.a0(glc.t0);
        a0.a.b(new d40(a0, ip9Var, (byte) 9));
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = mj7.s1(glc.t0).N0(chat.id);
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
            return ((lba) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            lba lbaVar = (lba) arrayList.get(i);
            int i4 = fh9Var.f;
            View view = fh9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                dca dcaVar = (dca) view;
                lbaVar.getClass();
                TLRPC.User user = lbaVar.c;
                if (user != null) {
                    dcaVar.setUser(user);
                    String str = lbaVar.g;
                    if (str != null) {
                        dcaVar.setSubtitle(str);
                        gzb.W(dcaVar.e, eyb.l5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = lbaVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            dcaVar.setUser(glc.h(glc.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            dcaVar.setUser(mj7.s1(glc.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = mj7.s1(glc.t0).M0(Long.valueOf(inputPeer.chat_id));
                            dcaVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = mj7.s1(glc.t0).M0(Long.valueOf(inputPeer.channel_id));
                            dcaVar.h(F(M02), M02);
                        }
                    }
                }
                dcaVar.c(lbaVar.j, false);
                dcaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((lba) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                dcaVar.setDivider(z);
                if (i6 < this.n.size() && ((lba) this.n.get(i6)).a == 7) {
                    dcaVar.setDivider(false);
                }
                dcaVar.setOptions(lbaVar.m);
                wlc wlcVar = lbaVar.n;
                wlc wlcVar2 = lbaVar.o;
                ImageView imageView = dcaVar.G;
                ImageView imageView2 = dcaVar.E;
                if (wlcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dcaVar.y = z2;
                if (z2 && dcaVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(wlcVar);
                if (wlcVar2 == null) {
                    z3 = false;
                }
                dcaVar.F = z3;
                if (z3 && dcaVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(wlcVar2);
                dcaVar.g(this.E, false);
            } else if (i4 == 6) {
                uba ubaVar = (uba) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((lba) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                ubaVar.w = lbaVar.e;
                ubaVar.f();
                ubaVar.setDivider(z3);
                ubaVar.c(lbaVar.j, false);
            } else if (i4 == -1) {
                int i7 = lbaVar.k;
                if (i7 < 0) {
                    i7 = (int) (bm.q.y * 0.3f);
                }
                view.setLayoutParams(new rg9(-1, i7));
            } else if (i4 == 7) {
                ((wba) view).setLetter(lbaVar.f);
            } else if (i4 == 5) {
                try {
                    ((xcb) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                vb5 vb5Var = (vb5) view;
                if (TextUtils.equals(vb5Var.getText(), lbaVar.f)) {
                    String str2 = lbaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    vb5Var.a(str2, lbaVar.l);
                } else {
                    vb5Var.setText(ry3.q(lbaVar.f, vb5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(lbaVar.g)) {
                        String str3 = lbaVar.g;
                        jsb jsbVar = lbaVar.l;
                        mj mjVar = vb5Var.b;
                        mjVar.c(str3, false, true);
                        mjVar.setOnClickListener(jsbVar);
                        mjVar.setVisibility(0);
                    }
                }
                this.w = vb5Var;
            } else if (i4 == 9) {
                yub yubVar = (yub) view;
                yubVar.g(eyb.p6, eyb.o6);
                yubVar.o(lbaVar.i, lbaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != lbaVar.p) {
                    bm.E2(lbaVar.p);
                    frameLayout.addView(lbaVar.p, j3f.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View vb5Var;
        dca dcaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            dcaVar = view;
        } else if (i == 3) {
            dcaVar = new dca(this.e, this.x, this.y, this.d, this.s);
        } else {
            ayb aybVar = this.d;
            if (i == 5) {
                xcb xcbVar = new xcb(context, null, 1, aybVar);
                xcbVar.d.setText(ii6.M0(2131747813, null));
                xcbVar.e.setText(ii6.M0(2131745447, null));
                xcbVar.a.setTranslationY(bm.M(24.0f));
                dcaVar = xcbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    vb5Var = new wba(context, aybVar);
                    vb5Var.setTag(-33024);
                    if (z) {
                        vb5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    vb5Var = new uba(context, aybVar);
                    vb5Var.setTag(-33024);
                    if (z) {
                        vb5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    vb5Var = new vb5(context, aybVar);
                    vb5Var.setTag(-33024);
                    if (z) {
                        vb5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    yub yubVar = new yub(context, aybVar);
                    yubVar.n = (byte) 16;
                    yubVar.y = 19;
                    dcaVar = yubVar;
                } else if (i == 10) {
                    dcaVar = new FrameLayout(context);
                } else {
                    dcaVar = new View(context);
                }
                dcaVar = vb5Var;
            }
        }
        return new fh9(dcaVar);
    }

    @Override
    public final void y(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof dca) {
            ((dca) view).g(this.E, false);
        }
    }
}
