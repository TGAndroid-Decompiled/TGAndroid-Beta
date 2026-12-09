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
public final class laa extends oa {
    public final iwb d;
    public final Context e;
    public hf9 f;
    public ArrayList n;
    public boolean s;
    public bb5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public laa(iwb iwbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = iwbVar;
        xx9 xx9Var = new xx9(this, (byte) 3);
        ml7 a0 = ml7.a0(njc.t0);
        a0.a.b(new f40(a0, xx9Var, (byte) 9));
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 3 && i != 6 && i != 9) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = xi7.s1(njc.t0).N0(chat.id);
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
            return ((kaa) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        ArrayList arrayList = this.n;
        if (arrayList != null && i >= 0) {
            kaa kaaVar = (kaa) arrayList.get(i);
            int i4 = ig9Var.f;
            View view = ig9Var.a;
            int i5 = 8;
            boolean z3 = true;
            if (i4 == 3) {
                cba cbaVar = (cba) view;
                kaaVar.getClass();
                TLRPC.User user = kaaVar.c;
                if (user != null) {
                    cbaVar.setUser(user);
                    String str = kaaVar.g;
                    if (str != null) {
                        cbaVar.setSubtitle(str);
                        lxb.W(cbaVar.e, nwb.r5, this.d);
                    }
                } else {
                    TLRPC.InputPeer inputPeer = kaaVar.d;
                    if (inputPeer != null) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                            cbaVar.setUser(njc.h(njc.t0).f());
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            cbaVar.setUser(xi7.s1(njc.t0).X1(Long.valueOf(inputPeer.user_id)));
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                            TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(inputPeer.chat_id));
                            cbaVar.h(F(M0), M0);
                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                            TLRPC.Chat M02 = xi7.s1(njc.t0).M0(Long.valueOf(inputPeer.channel_id));
                            cbaVar.h(F(M02), M02);
                        }
                    }
                }
                cbaVar.c(kaaVar.j, false);
                cbaVar.i(false, 1.0f);
                int i6 = i + 1;
                if (i6 < this.n.size() && ((kaa) this.n.get(i6)).a != i4) {
                    z = false;
                } else {
                    z = true;
                }
                cbaVar.setDivider(z);
                if (i6 < this.n.size() && ((kaa) this.n.get(i6)).a == 7) {
                    cbaVar.setDivider(false);
                }
                cbaVar.setOptions(kaaVar.m);
                ekc ekcVar = kaaVar.n;
                ekc ekcVar2 = kaaVar.o;
                ImageView imageView = cbaVar.G;
                ImageView imageView2 = cbaVar.E;
                if (ekcVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                cbaVar.y = z2;
                if (z2 && cbaVar.H) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                imageView2.setVisibility(i3);
                imageView2.setOnClickListener(ekcVar);
                if (ekcVar2 == null) {
                    z3 = false;
                }
                cbaVar.F = z3;
                if (z3 && cbaVar.H) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                imageView.setOnClickListener(ekcVar2);
                cbaVar.g(this.E, false);
            } else if (i4 == 6) {
                taa taaVar = (taa) view;
                if (i >= this.n.size() - 1 || (i2 = i + 1) >= this.n.size() - 1 || ((kaa) this.n.get(i2)).a == 7) {
                    z3 = false;
                }
                taaVar.w = kaaVar.e;
                taaVar.f();
                taaVar.setDivider(z3);
                taaVar.c(kaaVar.j, false);
            } else if (i4 == -1) {
                int i7 = kaaVar.k;
                if (i7 < 0) {
                    i7 = (int) (bm.q.y * 0.3f);
                }
                view.setLayoutParams(new uf9(-1, i7));
            } else if (i4 == 7) {
                ((vaa) view).setLetter(kaaVar.f);
            } else if (i4 == 5) {
                try {
                    ((kbb) view).b.getImageReceiver().w0(false);
                } catch (Exception unused) {
                }
            } else if (i4 == 8) {
                bb5 bb5Var = (bb5) view;
                if (TextUtils.equals(bb5Var.getText(), kaaVar.f)) {
                    String str2 = kaaVar.g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    bb5Var.a(str2, kaaVar.l);
                } else {
                    bb5Var.setText(dy3.p(kaaVar.f, bb5Var.getTextView(), null));
                    if (!TextUtils.isEmpty(kaaVar.g)) {
                        String str3 = kaaVar.g;
                        ahb ahbVar = kaaVar.l;
                        mj mjVar = bb5Var.b;
                        mjVar.c(str3, false, true);
                        mjVar.setOnClickListener(ahbVar);
                        mjVar.setVisibility(0);
                    }
                }
                this.w = bb5Var;
            } else if (i4 == 9) {
                gtb gtbVar = (gtb) view;
                gtbVar.g(nwb.v6, nwb.u6);
                gtbVar.o(kaaVar.i, kaaVar.f, false);
            } else if (i4 == 10) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != kaaVar.p) {
                    bm.E2(kaaVar.p);
                    frameLayout.addView(kaaVar.p, k1f.c(-2.0f, -1));
                }
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View bb5Var;
        cba cbaVar;
        Context context = this.e;
        if (i == -1) {
            View view = new View(context);
            view.setTag(-33024);
            cbaVar = view;
        } else if (i == 3) {
            cbaVar = new cba(this.e, this.x, this.y, this.d, this.s);
        } else {
            iwb iwbVar = this.d;
            if (i == 5) {
                kbb kbbVar = new kbb(context, null, 1, iwbVar);
                kbbVar.d.setText(kh6.M0(2131747837, null));
                kbbVar.e.setText(kh6.M0(2131745471, null));
                kbbVar.a.setTranslationY(bm.M(24.0f));
                cbaVar = kbbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    bb5Var = new vaa(context, iwbVar);
                    bb5Var.setTag(-33024);
                    if (z) {
                        bb5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    bb5Var = new taa(context, iwbVar);
                    bb5Var.setTag(-33024);
                    if (z) {
                        bb5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    bb5Var = new bb5(context, iwbVar);
                    bb5Var.setTag(-33024);
                    if (z) {
                        bb5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    gtb gtbVar = new gtb(context, iwbVar);
                    gtbVar.n = (byte) 16;
                    gtbVar.x = 19;
                    cbaVar = gtbVar;
                } else if (i == 10) {
                    cbaVar = new FrameLayout(context);
                } else {
                    cbaVar = new View(context);
                }
                cbaVar = bb5Var;
            }
        }
        return new ig9(cbaVar);
    }

    @Override
    public final void y(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof cba) {
            ((cba) view).g(this.E, false);
        }
    }
}
