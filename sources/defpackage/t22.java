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
public final class t22 {
    public final e a;
    public final TLRPC.Chat b;
    public final int c;
    public FrameLayout d;
    public q22 e;
    public LinearLayout f;
    public TextView g;
    public ImageView h;
    public r22 i;
    public TLRPC.ChatFull j;
    public int k;
    public int l = -1;
    public s22 m;

    public t22(e eVar, TLRPC.Chat chat) {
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
                    cq7 messagesController = eVar.getMessagesController();
                    long j = chat.id;
                    i = messagesController.d4.getInt("chatPendingRequests" + j, 0);
                    this.l = i;
                }
                if (this.k != i) {
                    if (i != 0 && chat != null) {
                        eVar.getMessagesController().X4(0, chat.id);
                    }
                } else {
                    return;
                }
            }
            s22 s22Var = this.m;
            if (s22Var != null) {
                s22Var.g(z, z2);
            }
        }
    }

    public final FrameLayout b() {
        if (this.d == null) {
            e eVar = this.a;
            FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
            this.d = frameLayout;
            frameLayout.setBackground(d7c.L0(false));
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final t22 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    t22 t22Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = t22Var.a;
                            r22 r22Var = t22Var.i;
                            if (r22Var == null) {
                                r22Var = new r22(t22Var, eVar2, t22Var.b.id);
                                t22Var.i = r22Var;
                            }
                            eVar2.showDialog(r22Var);
                            return;
                        default:
                            t22Var.a.getMessagesController().X4(t22Var.k, t22Var.b.id);
                            t22Var.l = t22Var.k;
                            t22Var.a(false, true);
                            return;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(eVar.getParentActivity());
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            this.d.addView(this.f, eff.d(-1, -1.0f, 48, 0.0f, 0.0f, 100.0f, 0.0f));
            q22 q22Var = new q22((byte) 0, eVar.getParentActivity(), false);
            this.e = q22Var;
            q22Var.setAvatarsTextSize(cn.M(18.0f));
            cf0 cf0Var = this.e.a;
            for (int i = 0; i < cf0Var.c.length; i++) {
                cf0Var.j(0, 0, null);
            }
            this.f.addView(this.e, eff.d(-2, -1.0f, 48, 8.0f, 0.0f, 10.0f, 0.0f));
            TextView textView = new TextView(eVar.getParentActivity());
            this.g = textView;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            this.g.setGravity(16);
            this.g.setSingleLine();
            this.g.setText((CharSequence) null);
            f8c.X(this.g, d7c.Qe, eVar.getResourceProvider());
            this.g.setTypeface(cn.o());
            this.f.addView(this.g, eff.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.h = new ImageView(eVar.getParentActivity());
            int i2 = d7c.r7;
            int themedColor = eVar.getThemedColor(i2);
            k3a d0 = d7c.d0(436207615 & themedColor, 1, cn.M(14.0f));
            int i3 = themedColor >>> 24;
            ImageView imageView = this.h;
            if (i3 == 255) {
                f8c.R(imageView, d0, null, f8c.g(i2, 25), eVar.getResourceProvider());
            } else {
                imageView.setBackground(d0);
            }
            f8c.s(this.h, d7c.Oe, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.h.setContentDescription(uo6.M0(2131751964, null));
            this.h.setImageResource(2131231997);
            this.h.setScaleType(ImageView.ScaleType.CENTER);
            this.h.setOnClickListener(new View.OnClickListener(this) {
                public final t22 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    t22 t22Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = t22Var.a;
                            r22 r22Var = t22Var.i;
                            if (r22Var == null) {
                                r22Var = new r22(t22Var, eVar2, t22Var.b.id);
                                t22Var.i = r22Var;
                            }
                            eVar2.showDialog(r22Var);
                            return;
                        default:
                            t22Var.a.getMessagesController().X4(t22Var.k, t22Var.b.id);
                            t22Var.l = t22Var.k;
                            t22Var.a(false, true);
                            return;
                    }
                }
            });
            this.d.addView(this.h, eff.d(36, -1.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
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
                    eVar.getMessagesController().X4(0, chat.id);
                    this.l = 0;
                }
                a(false, z);
                this.k = 0;
            } else if (this.k != i) {
                this.k = i;
                this.g.setText(uo6.G(i, "JoinUsersRequests", new Object[0]));
                a(true, z);
                if (list != null && !list.isEmpty()) {
                    int min = Math.min(3, list.size());
                    for (int i2 = 0; i2 < min; i2++) {
                        TLRPC.User b2 = eVar.getMessagesController().b2((Long) list.get(i2));
                        if (b2 != null) {
                            this.e.b(i2, this.c, b2);
                        }
                    }
                    this.e.setCount(min);
                    this.e.a(true);
                }
            }
        }
    }
}
