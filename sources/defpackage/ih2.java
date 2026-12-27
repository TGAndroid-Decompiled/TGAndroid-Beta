package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ih2 extends e implements a38 {
    public xj9 H;
    public final ArrayList I;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public oo9 f;
    public hh2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public xj9 x;
    public xj9 y;

    public ih2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.I = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(qo6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        or5 or5Var = new or5(context);
        or5Var.setText(qo6.M0(2131753713, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        xj9 xj9Var = new xj9(context, null);
        this.x = xj9Var;
        xj9Var.c(qo6.M0(2131754244, null), false, true);
        xj9 xj9Var2 = new xj9(context, null);
        this.y = xj9Var2;
        xj9Var2.c(qo6.M0(2131744819, null), false, true);
        xj9 xj9Var3 = new xj9(context, null);
        this.H = xj9Var3;
        xj9Var3.c(qo6.M0(2131747744, null), false, false);
        this.r.addView(or5Var, tzg.o(-1, -2));
        this.r.addView(this.x, tzg.o(-1, -2));
        this.r.addView(this.y, tzg.o(-1, -2));
        this.r.addView(this.H, tzg.o(-1, -2));
        ArrayList arrayList = this.I;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.H);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final ih2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ih2 ih2Var = this.b;
                switch (b) {
                    case 0:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ih2 ih2Var2 = ih2Var;
                                switch (b2) {
                                    case 0:
                                        ih2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ih2Var2.i0(1, true);
                                        return;
                                    default:
                                        ih2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ih2 ih2Var2 = ih2Var;
                                switch (b2) {
                                    case 0:
                                        ih2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ih2Var2.i0(1, true);
                                        return;
                                    default:
                                        ih2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ih2 ih2Var2 = ih2Var;
                                switch (b2) {
                                    case 0:
                                        ih2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ih2Var2.i0(1, true);
                                        return;
                                    default:
                                        ih2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final ih2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ih2 ih2Var = this.b;
                switch (b) {
                    case 0:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ih2 ih2Var2 = ih2Var;
                                switch (b2) {
                                    case 0:
                                        ih2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ih2Var2.i0(1, true);
                                        return;
                                    default:
                                        ih2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ih2 ih2Var2 = ih2Var;
                                switch (b2) {
                                    case 0:
                                        ih2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ih2Var2.i0(1, true);
                                        return;
                                    default:
                                        ih2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ih2 ih2Var2 = ih2Var;
                                switch (b2) {
                                    case 0:
                                        ih2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ih2Var2.i0(1, true);
                                        return;
                                    default:
                                        ih2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final ih2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ih2 ih2Var = this.b;
                switch (b) {
                    case 0:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ih2 ih2Var2 = ih2Var;
                                switch (b2) {
                                    case 0:
                                        ih2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ih2Var2.i0(1, true);
                                        return;
                                    default:
                                        ih2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ih2 ih2Var2 = ih2Var;
                                switch (b2) {
                                    case 0:
                                        ih2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ih2Var2.i0(1, true);
                                        return;
                                    default:
                                        ih2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ih2 ih2Var2 = ih2Var;
                                switch (b2) {
                                    case 0:
                                        ih2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        ih2Var2.i0(1, true);
                                        return;
                                    default:
                                        ih2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        xj9 xj9Var4 = this.x;
        int i = ord.X5;
        int v0 = ord.v0(null, i, false);
        int i2 = ord.c6;
        qsd.R(xj9Var4, ord.e0(v0, ord.v0(null, i2, false)), qsd.M(i), qsd.M(i2), null);
        qsd.R(this.y, ord.e0(ord.v0(null, i, false), ord.v0(null, i2, false)), qsd.M(i), qsd.M(i2), null);
        qsd.R(this.H, ord.e0(ord.v0(null, i, false), ord.v0(null, i2, false)), qsd.M(i), qsd.M(i2), null);
        i0(this.w, false);
        oo9 oo9Var = new oo9(context, null);
        this.f = oo9Var;
        oo9Var.setLayoutManager(new xh6());
        oo9 oo9Var2 = this.f;
        hh2 hh2Var = new hh2(this, context);
        this.h = hh2Var;
        oo9Var2.setAdapter(hh2Var);
        this.f.setOnItemClickListener(new t(this, (byte) 12));
        frameLayout.addView(this.f, tzg.g());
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
            if (i == e38.e5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == e38.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                yw5 yw5Var = this.parentLayout;
                if (yw5Var != null && yw5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return c7h.a(new k30(this, (byte) 4), ord.X5, ord.A6, ord.t6, ord.c6, ord.U6, ord.v6, ord.j7, ord.Z5, ord.a6, ord.I6, ord.J6, ord.K6, ord.L6);
    }

    public final void i0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.I;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                xj9 xj9Var = (xj9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                xj9Var.a(z2, z);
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
                hh2 hh2Var = this.h;
                if (hh2Var != null && z) {
                    hh2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                hh2 hh2Var2 = this.h;
                if (hh2Var2 != null && z) {
                    hh2Var2.q(2, arrayList2.size() + 1);
                }
            }
            hh2 hh2Var3 = this.h;
            if (hh2Var3 != null && z) {
                hh2Var3.g(1);
            }
            hh2 hh2Var4 = this.h;
            if (hh2Var4 != null && !z) {
                hh2Var4.f();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        kq7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        this.a = O0;
        if (O0 == null) {
            TLRPC.Chat R = at7.b0(this.currentAccount).R(j);
            this.a = R;
            if (R != null) {
                getMessagesController().h4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull I0 = at7.b0(this.currentAccount).I0(this.c, yg2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = I0;
                    if (I0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, e38.e5);
        getNotificationCenter().b(this, e38.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        kq7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        ?? tLMethod = new TLMethod();
        long j = this.c;
        tLMethod.peer = messagesController.n1(-j);
        if (i == 2) {
            tLMethod.available_reactions = new TLObject();
        } else if (i == 0) {
            tLMethod.available_reactions = new TLObject();
        } else {
            h2c h2cVar = new h2c();
            tLMethod.available_reactions = h2cVar;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                h2cVar.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tLMethod, new zl7(messagesController, j, (Object) tLMethod, (byte) 5));
        getNotificationCenter().n(this, e38.e5);
        getNotificationCenter().n(this, e38.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
