package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e10 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;
    public final Object h;

    public e10(i20 i20Var, boolean z, y57 y57Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = i20Var;
        this.b = z;
        this.f = y57Var;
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
                final i20 i20Var = (i20) callback;
                y57 y57Var = (y57) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (td4.r(tL_error.text)) {
                        if (!this.b && y57Var.e1() >= 0) {
                            if (y57.B0(y57Var.k) >= 0) {
                                final int e1 = y57Var.e1();
                                TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                tL_messages_getMessages.id.add(Integer.valueOf(e1));
                                ConnectionsManager.getInstance(i20Var.a).sendRequest(tL_messages_getMessages, new RequestDelegate() {
                                    @Override
                                    public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                        byte b2 = r5;
                                        TLRPC.Message message = null;
                                        Runnable runnable2 = runnable;
                                        boolean z2 = z;
                                        int i = e1;
                                        final i20 i20Var2 = i20Var;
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
                                                        i20Var2.M0(new y57(i20Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        gl.d3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                i20 i20Var3 = i20Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new e31((FrameLayout) i20Var3.b, i20Var3.J0).t(sc6.a0(null, null, 2131743525, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new e31((FrameLayout) i20Var3.b, i20Var3.J0).t(sc6.a0(null, null, 2131743525, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    gl.d3(new f10(i20Var2, tL_error2, (byte) 3));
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
                                                        i20Var2.M0(new y57(i20Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        gl.d3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                i20 i20Var3 = i20Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new e31((FrameLayout) i20Var3.b, i20Var3.J0).t(sc6.a0(null, null, 2131743525, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new e31((FrameLayout) i20Var3.b, i20Var3.J0).t(sc6.a0(null, null, 2131743525, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    gl.d3(new f10(i20Var2, tL_error2, (byte) 2));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                            final int e12 = y57Var.e1();
                            TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                            tL_channels_getMessages.channel = ce7.s1(i20Var.a).h1(-y57.B0(y57Var.k));
                            tL_channels_getMessages.id.add(Integer.valueOf(e12));
                            ConnectionsManager.getInstance(i20Var.a).sendRequest(tL_channels_getMessages, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b2 = r5;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = e12;
                                    final i20 i20Var2 = i20Var;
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
                                                    i20Var2.M0(new y57(i20Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    gl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            i20 i20Var3 = i20Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new e31((FrameLayout) i20Var3.b, i20Var3.J0).t(sc6.a0(null, null, 2131743525, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new e31((FrameLayout) i20Var3.b, i20Var3.J0).t(sc6.a0(null, null, 2131743525, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                gl.d3(new f10(i20Var2, tL_error2, (byte) 3));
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
                                                    i20Var2.M0(new y57(i20Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    gl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            i20 i20Var3 = i20Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new e31((FrameLayout) i20Var3.b, i20Var3.J0).t(sc6.a0(null, null, 2131743525, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new e31((FrameLayout) i20Var3.b, i20Var3.J0).t(sc6.a0(null, null, 2131743525, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                gl.d3(new f10(i20Var2, tL_error2, (byte) 2));
                                                return;
                                            } else {
                                                return;
                                            }
                                    }
                                }
                            });
                            return;
                        }
                        gl.d3(new f10(i20Var, tL_error, (byte) 0));
                        return;
                    }
                    gl.d3(new f10(i20Var, tL_error, (byte) 1));
                }
                gl.d3(new af2(i20Var, this.d, z, document, runnable));
                return;
            default:
                final ol8 ol8Var = (ol8) callback;
                final ce7 ce7Var = (ce7) obj3;
                final TLRPC.TL_channels_searchPosts tL_channels_searchPosts = (TLRPC.TL_channels_searchPosts) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl8.run():void");
                    }
                });
                return;
        }
    }

    public e10(ol8 ol8Var, ce7 ce7Var, boolean z, TLRPC.TL_channels_searchPosts tL_channels_searchPosts, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = ol8Var;
        this.f = ce7Var;
        this.b = z;
        this.g = tL_channels_searchPosts;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}
