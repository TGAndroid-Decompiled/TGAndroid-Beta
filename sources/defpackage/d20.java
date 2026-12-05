package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d20 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;
    public final Object h;

    public d20(g30 g30Var, boolean z, e97 e97Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = g30Var;
        this.b = z;
        this.f = e97Var;
        this.c = z2;
        this.g = runnable;
        this.d = j;
        this.h = document;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                final g30 g30Var = (g30) callback;
                e97 e97Var = (e97) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (ag4.r(tL_error.text)) {
                        if (!this.b && e97Var.f1() >= 0) {
                            if (e97.B0(e97Var.k) >= 0) {
                                final int f1 = e97Var.f1();
                                TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                tL_messages_getMessages.id.add(Integer.valueOf(f1));
                                ConnectionsManager.getInstance(g30Var.a).sendRequest(tL_messages_getMessages, new RequestDelegate() {
                                    @Override
                                    public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                        byte b2 = r5;
                                        TLRPC.Message message = null;
                                        Runnable runnable2 = runnable;
                                        boolean z2 = z;
                                        int i = f1;
                                        final g30 g30Var2 = g30Var;
                                        switch (b2) {
                                            case 0:
                                                if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                    int i2 = 0;
                                                    while (true) {
                                                        if (i2 < messages_messages.messages.size()) {
                                                            if (messages_messages.messages.get(i2).id == i) {
                                                                message = messages_messages.messages.get(i2);
                                                            } else {
                                                                i2++;
                                                            }
                                                        }
                                                    }
                                                    if (message != null) {
                                                        g30Var2.G0(new e97(g30Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        pl.e3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                g30 g30Var3 = g30Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new c41((FrameLayout) g30Var3.b, g30Var3.H0).t(ag6.a0(null, null, 2131743474, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new c41((FrameLayout) g30Var3.b, g30Var3.H0).t(ag6.a0(null, null, 2131743474, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    pl.e3(new e20(g30Var2, tL_error2, (byte) 3));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            default:
                                                if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < messages_messages2.messages.size()) {
                                                            if (messages_messages2.messages.get(i3).id == i) {
                                                                message = messages_messages2.messages.get(i3);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                    if (message != null) {
                                                        g30Var2.G0(new e97(g30Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        pl.e3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                g30 g30Var3 = g30Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new c41((FrameLayout) g30Var3.b, g30Var3.H0).t(ag6.a0(null, null, 2131743474, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new c41((FrameLayout) g30Var3.b, g30Var3.H0).t(ag6.a0(null, null, 2131743474, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    pl.e3(new e20(g30Var2, tL_error2, (byte) 2));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                            final int f12 = e97Var.f1();
                            TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                            tL_channels_getMessages.channel = kh7.s1(g30Var.a).h1(-e97.B0(e97Var.k));
                            tL_channels_getMessages.id.add(Integer.valueOf(f12));
                            ConnectionsManager.getInstance(g30Var.a).sendRequest(tL_channels_getMessages, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b2 = r5;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = f12;
                                    final g30 g30Var2 = g30Var;
                                    switch (b2) {
                                        case 0:
                                            if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < messages_messages.messages.size()) {
                                                        if (messages_messages.messages.get(i2).id == i) {
                                                            message = messages_messages.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message != null) {
                                                    g30Var2.G0(new e97(g30Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    pl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            g30 g30Var3 = g30Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new c41((FrameLayout) g30Var3.b, g30Var3.H0).t(ag6.a0(null, null, 2131743474, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new c41((FrameLayout) g30Var3.b, g30Var3.H0).t(ag6.a0(null, null, 2131743474, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                pl.e3(new e20(g30Var2, tL_error2, (byte) 3));
                                                return;
                                            } else {
                                                return;
                                            }
                                        default:
                                            if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < messages_messages2.messages.size()) {
                                                        if (messages_messages2.messages.get(i3).id == i) {
                                                            message = messages_messages2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message != null) {
                                                    g30Var2.G0(new e97(g30Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    pl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            g30 g30Var3 = g30Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new c41((FrameLayout) g30Var3.b, g30Var3.H0).t(ag6.a0(null, null, 2131743474, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new c41((FrameLayout) g30Var3.b, g30Var3.H0).t(ag6.a0(null, null, 2131743474, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                pl.e3(new e20(g30Var2, tL_error2, (byte) 2));
                                                return;
                                            } else {
                                                return;
                                            }
                                    }
                                }
                            });
                            return;
                        }
                        pl.e3(new e20(g30Var, tL_error, (byte) 0));
                        return;
                    }
                    pl.e3(new e20(g30Var, tL_error, (byte) 1));
                }
                pl.e3(new hg2(g30Var, this.d, z, document, runnable));
                return;
            default:
                final bq8 bq8Var = (bq8) callback;
                final kh7 kh7Var = (kh7) obj3;
                final TLRPC.TL_channels_searchPosts tL_channels_searchPosts = (TLRPC.TL_channels_searchPosts) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq8.run():void");
                    }
                });
                return;
        }
    }

    public d20(bq8 bq8Var, kh7 kh7Var, boolean z, TLRPC.TL_channels_searchPosts tL_channels_searchPosts, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = bq8Var;
        this.f = kh7Var;
        this.b = z;
        this.g = tL_channels_searchPosts;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}
