package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.tlgen.TLMethod_messages_getMessages;
public final class m20 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;
    public final Object h;

    public m20(p30 p30Var, boolean z, fc7 fc7Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = p30Var;
        this.b = z;
        this.f = fc7Var;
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
                final p30 p30Var = (p30) callback;
                fc7 fc7Var = (fc7) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (vg4.r(tL_error.text)) {
                        if (!this.b && fc7Var.i1() >= 0) {
                            if (fc7.E0(fc7Var.k) >= 0) {
                                final int i1 = fc7Var.i1();
                                TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                                tLMethod_messages_getMessages.id.add(pk7.j1(i1));
                                ConnectionsManager.getInstance(p30Var.a).sendRequest(tLMethod_messages_getMessages, new RequestDelegate() {
                                    @Override
                                    public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                        byte b2 = r5;
                                        TLRPC.Message message = null;
                                        Runnable runnable2 = runnable;
                                        boolean z2 = z;
                                        int i = i1;
                                        final p30 p30Var2 = p30Var;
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
                                                        p30Var2.H0(new fc7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        bm.g3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                p30 p30Var3 = p30Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    bm.g3(new n20(p30Var2, tL_error2, (byte) 3));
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
                                                        p30Var2.H0(new fc7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        bm.g3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                p30 p30Var3 = p30Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    bm.g3(new n20(p30Var2, tL_error2, (byte) 2));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                            final int i12 = fc7Var.i1();
                            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                            tLMethod_channels_getMessages.channel = pk7.u1(p30Var.a).h1(-fc7.E0(fc7Var.k));
                            tLMethod_channels_getMessages.id.add(pk7.j1(i12));
                            ConnectionsManager.getInstance(p30Var.a).sendRequest(tLMethod_channels_getMessages, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b2 = r5;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = i12;
                                    final p30 p30Var2 = p30Var;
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
                                                    p30Var2.H0(new fc7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            p30 p30Var3 = p30Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                bm.g3(new n20(p30Var2, tL_error2, (byte) 3));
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
                                                    p30Var2.H0(new fc7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            p30 p30Var3 = p30Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                bm.g3(new n20(p30Var2, tL_error2, (byte) 2));
                                                return;
                                            } else {
                                                return;
                                            }
                                    }
                                }
                            });
                            return;
                        }
                        bm.g3(new n20(p30Var, tL_error, (byte) 0));
                        return;
                    }
                    bm.g3(new n20(p30Var, tL_error, (byte) 1));
                }
                bm.g3(new yg2(p30Var, this.d, z, document, runnable));
                return;
            default:
                final zt8 zt8Var = (zt8) callback;
                final pk7 pk7Var = (pk7) obj3;
                final TLMethod_channels_searchPosts tLMethod_channels_searchPosts = (TLMethod_channels_searchPosts) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt8.run():void");
                    }
                });
                return;
        }
    }

    public m20(zt8 zt8Var, pk7 pk7Var, boolean z, TLMethod_channels_searchPosts tLMethod_channels_searchPosts, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = zt8Var;
        this.f = pk7Var;
        this.b = z;
        this.g = tLMethod_channels_searchPosts;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}
