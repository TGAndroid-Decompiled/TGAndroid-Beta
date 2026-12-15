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
public final class lba extends oa {
    public final yxb d;
    public final Context e;
    public dg9 f;
    public ArrayList n;
    public boolean s;
    public ub5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public lba(yxb yxbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = yxbVar;
        hp9 hp9Var = new hp9(this, (byte) 5);
        zl7 a0 = zl7.a0(dlc.t0);
        a0.a.b(new d40(a0, hp9Var, (byte) 9));
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = lj7.s1(dlc.t0).N0(chat.id);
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
            return ((kba) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            kba kbaVar = (kba) arrayList.get(i);
            int i4 = eh9Var.f;
            View view = eh9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                cca ccaVar = (cca) view;
                kbaVar.getClass();
                TLRPC.User user = kbaVar.c;
                if (user != null) {
                    ccaVar.setUser(user);
                    String str = kbaVar.g;
                    if (str != null) {
                        ccaVar.setSubtitle(str);
                        ezb.W(ccaVar.e, cyb.l5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = kbaVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            ccaVar.setUser(dlc.h(dlc.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            ccaVar.setUser(lj7.s1(dlc.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = lj7.s1(dlc.t0).M0(Long.valueOf(inputPeer.chat_id));
                            ccaVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = lj7.s1(dlc.t0).M0(Long.valueOf(inputPeer.channel_id));
                            ccaVar.h(F(M02), M02);
                        }
                    }
                }
                ccaVar.c(kbaVar.j, false);
                ccaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((kba) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                ccaVar.setDivider(z);
                if (i6 < this.n.size() && ((kba) this.n.get(i6)).a == 7) {
                    ccaVar.setDivider(false);
                }
                ccaVar.setOptions(kbaVar.m);
                ulc ulcVar = kbaVar.n;
                ulc ulcVar2 = kbaVar.o;
                ImageView imageView = ccaVar.G;
                ImageView imageView2 = ccaVar.E;
                if (ulcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ccaVar.y = z2;
                if (z2 && ccaVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(ulcVar);
                if (ulcVar2 == null) {
                    z3 = false;
                }
                ccaVar.F = z3;
                if (z3 && ccaVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(ulcVar2);
                ccaVar.g(this.E, false);
            } else if (i4 == 6) {
                tba tbaVar = (tba) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((kba) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                tbaVar.w = kbaVar.e;
                tbaVar.f();
                tbaVar.setDivider(z3);
                tbaVar.c(kbaVar.j, false);
            } else if (i4 == -1) {
                int i7 = kbaVar.k;
                if (i7 < 0) {
                    i7 = (int) (bm.q.y * 0.3f);
                }
                view.setLayoutParams(new qg9(-1, i7));
            } else if (i4 == 7) {
                ((vba) view).setLetter(kbaVar.f);
            } else if (i4 == 5) {
                try {
                    ((wcb) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                ub5 ub5Var = (ub5) view;
                if (TextUtils.equals(ub5Var.getText(), kbaVar.f)) {
                    String str2 = kbaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    ub5Var.a(str2, kbaVar.l);
                } else {
                    ub5Var.setText(qy3.q(kbaVar.f, ub5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(kbaVar.g)) {
                        String str3 = kbaVar.g;
                        fsb fsbVar = kbaVar.l;
                        mj mjVar = ub5Var.b;
                        mjVar.c(str3, false, true);
                        mjVar.setOnClickListener(fsbVar);
                        mjVar.setVisibility(0);
                    }
                }
                this.w = ub5Var;
            } else if (i4 == 9) {
                wub wubVar = (wub) view;
                wubVar.g(cyb.p6, cyb.o6);
                wubVar.o(kbaVar.i, kbaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != kbaVar.p) {
                    bm.E2(kbaVar.p);
                    frameLayout.addView(kbaVar.p, h3f.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View ub5Var;
        cca ccaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            ccaVar = view;
        } else if (i == 3) {
            ccaVar = new cca(this.e, this.x, this.y, this.d, this.s);
        } else {
            yxb yxbVar = this.d;
            if (i == 5) {
                wcb wcbVar = new wcb(context, null, 1, yxbVar);
                wcbVar.d.setText(hi6.M0(2131747813, null));
                wcbVar.e.setText(hi6.M0(2131745447, null));
                wcbVar.a.setTranslationY(bm.M(24.0f));
                ccaVar = wcbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    ub5Var = new vba(context, yxbVar);
                    ub5Var.setTag(-33024);
                    if (z) {
                        ub5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    ub5Var = new tba(context, yxbVar);
                    ub5Var.setTag(-33024);
                    if (z) {
                        ub5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    ub5Var = new ub5(context, yxbVar);
                    ub5Var.setTag(-33024);
                    if (z) {
                        ub5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    wub wubVar = new wub(context, yxbVar);
                    wubVar.n = (byte) 16;
                    wubVar.y = 19;
                    ccaVar = wubVar;
                } else if (i == 10) {
                    ccaVar = new FrameLayout(context);
                } else {
                    ccaVar = new View(context);
                }
                ccaVar = ub5Var;
            }
        }
        return new eh9(ccaVar);
    }

    @Override
    public final void y(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof cca) {
            ((cca) view).g(this.E, false);
        }
    }
}
