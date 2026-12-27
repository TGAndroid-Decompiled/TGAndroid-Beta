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
public final class o22 {
    public final e a;
    public final TLRPC.Chat b;
    public final int c;
    public FrameLayout d;
    public l22 e;
    public LinearLayout f;
    public TextView g;
    public ImageView h;
    public m22 i;
    public TLRPC.ChatFull j;
    public int k;
    public int l = -1;
    public n22 m;

    public o22(e eVar, TLRPC.Chat chat) {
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
                    kq7 messagesController = eVar.getMessagesController();
                    long j = chat.id;
                    i = messagesController.d4.getInt("chatPendingRequests" + j, 0);
                    this.l = i;
                }
                if (this.k != i) {
                    if (i != 0 && chat != null) {
                        eVar.getMessagesController().Y4(0, chat.id);
                    }
                } else {
                    return;
                }
            }
            n22 n22Var = this.m;
            if (n22Var != null) {
                n22Var.f(z, z2);
            }
        }
    }

    public final FrameLayout b() {
        if (this.d == null) {
            e eVar = this.a;
            FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
            this.d = frameLayout;
            frameLayout.setBackground(ord.L0(false));
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final o22 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    o22 o22Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = o22Var.a;
                            m22 m22Var = o22Var.i;
                            if (m22Var == null) {
                                m22Var = new m22(o22Var, eVar2, o22Var.b.id);
                                o22Var.i = m22Var;
                            }
                            eVar2.showDialog(m22Var);
                            return;
                        default:
                            o22Var.a.getMessagesController().Y4(o22Var.k, o22Var.b.id);
                            o22Var.l = o22Var.k;
                            o22Var.a(false, true);
                            return;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(eVar.getParentActivity());
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            this.d.addView(this.f, tzg.d(-1, -1.0f, 48, 0.0f, 0.0f, 100.0f, 0.0f));
            l22 l22Var = new l22((byte) 0, eVar.getParentActivity(), false);
            this.e = l22Var;
            l22Var.setAvatarsTextSize(an.M(18.0f));
            af0 af0Var = this.e.a;
            for (int i = 0; i < af0Var.c.length; i++) {
                af0Var.j(0, 0, null);
            }
            this.f.addView(this.e, tzg.d(-2, -1.0f, 48, 8.0f, 0.0f, 10.0f, 0.0f));
            TextView textView = new TextView(eVar.getParentActivity());
            this.g = textView;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            this.g.setGravity(16);
            this.g.setSingleLine();
            this.g.setText((CharSequence) null);
            qsd.X(this.g, ord.Qe, eVar.getResourceProvider());
            this.g.setTypeface(an.o());
            this.f.addView(this.g, tzg.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.h = new ImageView(eVar.getParentActivity());
            int i2 = ord.r7;
            int themedColor = eVar.getThemedColor(i2);
            e4a d0 = ord.d0(436207615 & themedColor, 1, an.M(14.0f));
            int i3 = themedColor >>> 24;
            ImageView imageView = this.h;
            if (i3 == 255) {
                qsd.R(imageView, d0, null, qsd.g(i2, 25), eVar.getResourceProvider());
            } else {
                imageView.setBackground(d0);
            }
            qsd.s(this.h, ord.Oe, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.h.setContentDescription(qo6.M0(2131751964, null));
            this.h.setImageResource(2131231997);
            this.h.setScaleType(ImageView.ScaleType.CENTER);
            this.h.setOnClickListener(new View.OnClickListener(this) {
                public final o22 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    o22 o22Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = o22Var.a;
                            m22 m22Var = o22Var.i;
                            if (m22Var == null) {
                                m22Var = new m22(o22Var, eVar2, o22Var.b.id);
                                o22Var.i = m22Var;
                            }
                            eVar2.showDialog(m22Var);
                            return;
                        default:
                            o22Var.a.getMessagesController().Y4(o22Var.k, o22Var.b.id);
                            o22Var.l = o22Var.k;
                            o22Var.a(false, true);
                            return;
                    }
                }
            });
            this.d.addView(this.h, tzg.d(36, -1.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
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
                    eVar.getMessagesController().Y4(0, chat.id);
                    this.l = 0;
                }
                a(false, z);
                this.k = 0;
            } else if (this.k != i) {
                this.k = i;
                this.g.setText(qo6.G(i, "JoinUsersRequests", new Object[0]));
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
