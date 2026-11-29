package defpackage;

import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o02 {
    public final e a;
    public final TLRPC.Chat b;
    public final int c;
    public FrameLayout d;
    public l02 e;
    public LinearLayout f;
    public TextView g;
    public ImageView h;
    public m02 i;
    public TLRPC.ChatFull j;
    public int k;
    public int l = -1;
    public n02 m;

    public o02(e eVar, TLRPC.Chat chat) {
        this.a = eVar;
        this.b = chat;
        this.c = eVar.getCurrentAccount();
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        if (this.d.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                int i = this.l;
                e eVar = this.a;
                TLRPC.Chat chat = this.b;
                if (i == -1 && chat != null) {
                    ye7 messagesController = eVar.getMessagesController();
                    long j = chat.id;
                    i = messagesController.Y3.getInt("chatPendingRequests" + j, 0);
                    this.l = i;
                }
                if (this.k != i) {
                    if (i != 0 && chat != null) {
                        eVar.getMessagesController().S4(0, chat.id);
                    }
                } else {
                    return;
                }
            }
            n02 n02Var = this.m;
            if (n02Var != null) {
                n02Var.e(z, z2);
            }
        }
    }

    public final FrameLayout b() {
        if (this.d == null) {
            e eVar = this.a;
            FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
            this.d = frameLayout;
            frameLayout.setBackground(brb.L0(false));
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final o02 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    o02 o02Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = o02Var.a;
                            m02 m02Var = o02Var.i;
                            if (m02Var == null) {
                                m02Var = new m02(o02Var, eVar2, o02Var.b.id);
                                o02Var.i = m02Var;
                            }
                            eVar2.showDialog(m02Var);
                            return;
                        default:
                            o02Var.a.getMessagesController().S4(o02Var.k, o02Var.b.id);
                            o02Var.l = o02Var.k;
                            o02Var.a(false, true);
                            return;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(eVar.getParentActivity());
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            this.d.addView(this.f, dve.d(-1, -1.0f, 48, 0.0f, 0.0f, 100.0f, 0.0f));
            l02 l02Var = new l02((byte) 0, eVar.getParentActivity(), false);
            this.e = l02Var;
            l02Var.setAvatarsTextSize(hm.L(18.0f));
            id0 id0Var = this.e.a;
            for (int i = 0; i < id0Var.c.length; i++) {
                id0Var.j(0, 0, null);
            }
            this.f.addView(this.e, dve.d(-2, -1.0f, 48, 8.0f, 0.0f, 10.0f, 0.0f));
            TextView textView = new TextView(eVar.getParentActivity());
            this.g = textView;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            this.g.setGravity(16);
            this.g.setSingleLine();
            this.g.setText((CharSequence) null);
            asb.X(this.g, brb.We, eVar.getResourceProvider());
            this.g.setTypeface(hm.o());
            this.f.addView(this.g, dve.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.h = new ImageView(eVar.getParentActivity());
            int i2 = brb.x7;
            int themedColor = eVar.getThemedColor(i2);
            hg0 f0 = brb.f0(436207615 & themedColor, 1, hm.L(14.0f));
            int i3 = themedColor >>> 24;
            ImageView imageView = this.h;
            if (i3 == 255) {
                asb.R(imageView, f0, null, asb.g(i2, 25), eVar.getResourceProvider());
            } else {
                imageView.setBackground(f0);
            }
            asb.s(this.h, brb.Ue, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.h.setContentDescription(nd6.M0(2131751974, null));
            this.h.setImageResource(2131231988);
            this.h.setScaleType(ImageView.ScaleType.CENTER);
            this.h.setOnClickListener(new View.OnClickListener(this) {
                public final o02 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    o02 o02Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = o02Var.a;
                            m02 m02Var = o02Var.i;
                            if (m02Var == null) {
                                m02Var = new m02(o02Var, eVar2, o02Var.b.id);
                                o02Var.i = m02Var;
                            }
                            eVar2.showDialog(m02Var);
                            return;
                        default:
                            o02Var.a.getMessagesController().S4(o02Var.k, o02Var.b.id);
                            o02Var.l = o02Var.k;
                            o02Var.a(false, true);
                            return;
                    }
                }
            });
            this.d.addView(this.h, dve.d(36, -1.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
            TLRPC.ChatFull chatFull = this.j;
            if (chatFull != null) {
                c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        return this.d;
    }

    public final void c(int i, List list, boolean z) {
        if (this.d != null) {
            e eVar = this.a;
            if (i <= 0) {
                TLRPC.Chat chat = this.b;
                if (chat != null) {
                    eVar.getMessagesController().S4(0, chat.id);
                    this.l = 0;
                }
                a(false, z);
                this.k = 0;
            } else if (this.k != i) {
                this.k = i;
                this.g.setText(nd6.G(i, "JoinUsersRequests", new Object[0]));
                a(true, z);
                if (list != null && !list.isEmpty()) {
                    int min = Math.min(3, list.size());
                    for (int i2 = 0; i2 < min; i2++) {
                        TLRPC.User Y1 = eVar.getMessagesController().Y1((Long) list.get(i2));
                        if (Y1 != null) {
                            this.e.b(i2, this.c, Y1);
                        }
                    }
                    this.e.setCount(min);
                    this.e.a(true);
                }
            }
        }
    }
}
