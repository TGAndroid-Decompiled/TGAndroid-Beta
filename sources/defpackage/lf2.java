package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_setChatAvailableReactions;
import org.telegram.ui.ActionBar.e;
public final class lf2 extends e implements tw7 {
    public jd9 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public bi9 f;
    public kf2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public jd9 x;
    public jd9 y;

    public lf2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.F = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    public final void a0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.F;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                jd9 jd9Var = (jd9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                jd9Var.a(z2, z);
                i2++;
            }
            ArrayList arrayList2 = this.n;
            if (i == 1) {
                if (z) {
                    this.d.clear();
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals("👍") || tL_availableReaction.reaction.equals("👎")) {
                            this.d.add(tL_availableReaction.reaction);
                        }
                    }
                    if (this.d.isEmpty() && arrayList2.size() >= 2) {
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(0)).reaction);
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(1)).reaction);
                    }
                }
                kf2 kf2Var = this.h;
                if (kf2Var != null && z) {
                    kf2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                kf2 kf2Var2 = this.h;
                if (kf2Var2 != null && z) {
                    kf2Var2.q(2, arrayList2.size() + 1);
                }
            }
            kf2 kf2Var3 = this.h;
            if (kf2Var3 != null && z) {
                kf2Var3.g(1);
            }
            kf2 kf2Var4 = this.h;
            if (kf2Var4 != null && !z) {
                kf2Var4.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(wi6.M0(2131745979, null));
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        jm5 jm5Var = new jm5(context);
        jm5Var.setText(wi6.M0(2131753745, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        jd9 jd9Var = new jd9(context, null);
        this.x = jd9Var;
        jd9Var.c(wi6.M0(2131754276, null), false, true);
        jd9 jd9Var2 = new jd9(context, null);
        this.y = jd9Var2;
        jd9Var2.c(wi6.M0(2131744847, null), false, true);
        jd9 jd9Var3 = new jd9(context, null);
        this.E = jd9Var3;
        jd9Var3.c(wi6.M0(2131747772, null), false, false);
        this.r.addView(jm5Var, o6f.o(-1, -2));
        this.r.addView(this.x, o6f.o(-1, -2));
        this.r.addView(this.y, o6f.o(-1, -2));
        this.r.addView(this.E, o6f.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final lf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final lf2 lf2Var = this.b;
                switch (b) {
                    case 0:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.a0(1, true);
                                        return;
                                    default:
                                        lf2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.a0(1, true);
                                        return;
                                    default:
                                        lf2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.a0(1, true);
                                        return;
                                    default:
                                        lf2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final lf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final lf2 lf2Var = this.b;
                switch (b) {
                    case 0:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.a0(1, true);
                                        return;
                                    default:
                                        lf2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.a0(1, true);
                                        return;
                                    default:
                                        lf2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.a0(1, true);
                                        return;
                                    default:
                                        lf2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
            public final lf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final lf2 lf2Var = this.b;
                switch (b) {
                    case 0:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.a0(1, true);
                                        return;
                                    default:
                                        lf2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.a0(1, true);
                                        return;
                                    default:
                                        lf2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.a0(1, true);
                                        return;
                                    default:
                                        lf2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        jd9 jd9Var4 = this.x;
        int i = p0c.X5;
        int v0 = p0c.v0(null, i, false);
        int i2 = p0c.c6;
        r1c.R(jd9Var4, p0c.e0(v0, p0c.v0(null, i2, false)), r1c.M(i), r1c.M(i2), null);
        r1c.R(this.y, p0c.e0(p0c.v0(null, i, false), p0c.v0(null, i2, false)), r1c.M(i), r1c.M(i2), null);
        r1c.R(this.E, p0c.e0(p0c.v0(null, i, false), p0c.v0(null, i2, false)), r1c.M(i), r1c.M(i2), null);
        a0(this.w, false);
        bi9 bi9Var = new bi9(context, null);
        this.f = bi9Var;
        bi9Var.setLayoutManager(new cc6());
        bi9 bi9Var2 = this.f;
        kf2 kf2Var = new kf2(this, context);
        this.h = kf2Var;
        bi9Var2.setAdapter(kf2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, o6f.g());
        this.f.z1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == xw7.d5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == xw7.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                tr5 tr5Var = this.parentLayout;
                if (tr5Var != null && tr5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return sdf.a(new b20(this, (byte) 4), p0c.X5, p0c.A6, p0c.t6, p0c.c6, p0c.U6, p0c.v6, p0c.j7, p0c.Z5, p0c.a6, p0c.I6, p0c.J6, p0c.K6, p0c.L6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        pk7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = en7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().d4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull H0 = en7.a0(this.currentAccount).H0(this.c, bf2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = H0;
                    if (H0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, xw7.d5);
        getNotificationCenter().b(this, xw7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pk7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        TLMethod_messages_setChatAvailableReactions tLMethod_messages_setChatAvailableReactions = new TLMethod_messages_setChatAvailableReactions();
        long j = this.c;
        tLMethod_messages_setChatAvailableReactions.peer = messagesController.l1(-j);
        if (i == 2) {
            tLMethod_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        } else if (i == 0) {
            tLMethod_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
        } else {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
            tLMethod_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                tL_chatReactionsSome.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tLMethod_messages_setChatAvailableReactions, new ig7(messagesController, j, tLMethod_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, xw7.d5);
        getNotificationCenter().n(this, xw7.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
