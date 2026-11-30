package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class md2 extends e implements ap7 {
    public q49 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public l99 f;
    public ld2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public q49 x;
    public q49 y;

    public md2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.F = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    public final void Y(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.F;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                q49 q49Var = (q49) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                q49Var.a(z2, z);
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
                ld2 ld2Var = this.h;
                if (ld2Var != null && z) {
                    ld2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                ld2 ld2Var2 = this.h;
                if (ld2Var2 != null && z) {
                    ld2Var2.q(2, arrayList2.size() + 1);
                }
            }
            ld2 ld2Var3 = this.h;
            if (ld2Var3 != null && z) {
                ld2Var3.g(1);
            }
            ld2 ld2Var4 = this.h;
            if (ld2Var4 != null && !z) {
                ld2Var4.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(sc6.M0(2131746106, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        kg5 kg5Var = new kg5(context);
        kg5Var.setText(sc6.M0(2131753744, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        q49 q49Var = new q49(context, null);
        this.x = q49Var;
        q49Var.c(sc6.M0(2131754276, null), false, true);
        q49 q49Var2 = new q49(context, null);
        this.y = q49Var2;
        q49Var2.c(sc6.M0(2131745012, null), false, true);
        q49 q49Var3 = new q49(context, null);
        this.E = q49Var3;
        q49Var3.c(sc6.M0(2131747898, null), false, false);
        this.r.addView(kg5Var, que.o(-1, -2));
        this.r.addView(this.x, que.o(-1, -2));
        this.r.addView(this.y, que.o(-1, -2));
        this.r.addView(this.E, que.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final md2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final md2 md2Var = this.b;
                switch (b) {
                    case 0:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                md2 md2Var2 = md2Var;
                                switch (b2) {
                                    case 0:
                                        md2Var2.Y(2, true);
                                        return;
                                    case 1:
                                        md2Var2.Y(1, true);
                                        return;
                                    default:
                                        md2Var2.Y(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                md2 md2Var2 = md2Var;
                                switch (b2) {
                                    case 0:
                                        md2Var2.Y(2, true);
                                        return;
                                    case 1:
                                        md2Var2.Y(1, true);
                                        return;
                                    default:
                                        md2Var2.Y(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                md2 md2Var2 = md2Var;
                                switch (b2) {
                                    case 0:
                                        md2Var2.Y(2, true);
                                        return;
                                    case 1:
                                        md2Var2.Y(1, true);
                                        return;
                                    default:
                                        md2Var2.Y(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final md2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final md2 md2Var = this.b;
                switch (b) {
                    case 0:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                md2 md2Var2 = md2Var;
                                switch (b2) {
                                    case 0:
                                        md2Var2.Y(2, true);
                                        return;
                                    case 1:
                                        md2Var2.Y(1, true);
                                        return;
                                    default:
                                        md2Var2.Y(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                md2 md2Var2 = md2Var;
                                switch (b2) {
                                    case 0:
                                        md2Var2.Y(2, true);
                                        return;
                                    case 1:
                                        md2Var2.Y(1, true);
                                        return;
                                    default:
                                        md2Var2.Y(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                md2 md2Var2 = md2Var;
                                switch (b2) {
                                    case 0:
                                        md2Var2.Y(2, true);
                                        return;
                                    case 1:
                                        md2Var2.Y(1, true);
                                        return;
                                    default:
                                        md2Var2.Y(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
            public final md2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final md2 md2Var = this.b;
                switch (b) {
                    case 0:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                md2 md2Var2 = md2Var;
                                switch (b2) {
                                    case 0:
                                        md2Var2.Y(2, true);
                                        return;
                                    case 1:
                                        md2Var2.Y(1, true);
                                        return;
                                    default:
                                        md2Var2.Y(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                md2 md2Var2 = md2Var;
                                switch (b2) {
                                    case 0:
                                        md2Var2.Y(2, true);
                                        return;
                                    case 1:
                                        md2Var2.Y(1, true);
                                        return;
                                    default:
                                        md2Var2.Y(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                md2 md2Var2 = md2Var;
                                switch (b2) {
                                    case 0:
                                        md2Var2.Y(2, true);
                                        return;
                                    case 1:
                                        md2Var2.Y(1, true);
                                        return;
                                    default:
                                        md2Var2.Y(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        q49 q49Var4 = this.x;
        int i = pqb.d6;
        int w0 = pqb.w0(null, i, false);
        int i2 = pqb.i6;
        nrb.R(q49Var4, pqb.g0(w0, pqb.w0(null, i2, false)), nrb.M(i), nrb.M(i2), null);
        nrb.R(this.y, pqb.g0(pqb.w0(null, i, false), pqb.w0(null, i2, false)), nrb.M(i), nrb.M(i2), null);
        nrb.R(this.E, pqb.g0(pqb.w0(null, i, false), pqb.w0(null, i2, false)), nrb.M(i), nrb.M(i2), null);
        Y(this.w, false);
        l99 l99Var = new l99(context, null);
        this.f = l99Var;
        l99Var.setLayoutManager(new a66());
        l99 l99Var2 = this.f;
        ld2 ld2Var = new ld2(this, context);
        this.h = ld2Var;
        l99Var2.setAdapter(ld2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, que.g());
        this.f.u1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ep7.Y4) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == ep7.y1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                vl5 vl5Var = this.parentLayout;
                if (vl5Var != null && vl5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return x1f.a(new t00(this, (byte) 4), pqb.d6, pqb.G6, pqb.z6, pqb.i6, pqb.a7, pqb.B6, pqb.p7, pqb.f6, pqb.g6, pqb.O6, pqb.P6, pqb.Q6, pqb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ce7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = rg7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().a4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull F0 = rg7.a0(this.currentAccount).F0(this.c, fd2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = F0;
                    if (F0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, ep7.Y4);
        getNotificationCenter().b(this, ep7.y1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ce7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        TLRPC.TL_messages_setChatAvailableReactions tL_messages_setChatAvailableReactions = new TLRPC.TL_messages_setChatAvailableReactions();
        long j = this.c;
        tL_messages_setChatAvailableReactions.peer = messagesController.j1(-j);
        if (i == 2) {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        } else if (i == 0) {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
        } else {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
            tL_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                tL_chatReactionsSome.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new w97(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, ep7.Y4);
        getNotificationCenter().n(this, ep7.y1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
