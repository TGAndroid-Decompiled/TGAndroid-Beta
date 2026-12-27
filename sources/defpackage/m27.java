package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m27 implements RequestDelegate {
    public final byte a;
    public final q57 b;

    public m27(q57 q57Var, byte b) {
        this.a = b;
        this.b = q57Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final q57 q57Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        q57 q57Var2 = q57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var3 = q57Var;
                                    q57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    q57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    q57Var3.getUserConfig().u(false);
                                    q57Var3.v1(q57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (q57Var3.currentAccount == mfe.w0) {
                                            q57Var3.o1(oz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    q57Var2.getMessagesStorage().a.b(new p27(q57Var2, (byte) 13));
                                    q57Var2.j0[0].clear();
                                    e38.f(q57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var4 = q57Var;
                                    q57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    q57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    q57Var4.getUserConfig().u(false);
                                    q57Var4.v1(q57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof ykc) {
                                    q57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof xkc) {
                                    xkc xkcVar = (xkc) tLObject2;
                                    q57Var2.A1(xkcVar.hash, currentTimeMillis, xkcVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var5 = q57Var;
                                    q57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    q57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    q57Var5.getUserConfig().u(false);
                                    q57Var5.v1(q57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var6 = q57Var;
                                    q57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    q57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    q57Var6.getUserConfig().u(false);
                                    q57Var6.v1(q57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tL_error != null) {
                    an.h3(new p27(q57Var, (byte) 11));
                    return;
                }
                q57Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                an.h3(new p27(q57Var, (byte) 12));
                return;
            case 2:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        q57 q57Var2 = q57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var3 = q57Var;
                                    q57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    q57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    q57Var3.getUserConfig().u(false);
                                    q57Var3.v1(q57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (q57Var3.currentAccount == mfe.w0) {
                                            q57Var3.o1(oz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    q57Var2.getMessagesStorage().a.b(new p27(q57Var2, (byte) 13));
                                    q57Var2.j0[0].clear();
                                    e38.f(q57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var4 = q57Var;
                                    q57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    q57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    q57Var4.getUserConfig().u(false);
                                    q57Var4.v1(q57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof ykc) {
                                    q57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof xkc) {
                                    xkc xkcVar = (xkc) tLObject2;
                                    q57Var2.A1(xkcVar.hash, currentTimeMillis, xkcVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var5 = q57Var;
                                    q57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    q57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    q57Var5.getUserConfig().u(false);
                                    q57Var5.v1(q57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var6 = q57Var;
                                    q57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    q57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    q57Var6.getUserConfig().u(false);
                                    q57Var6.v1(q57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                an.h3(new h57(q57Var, tL_error, tLObject, (byte) 0));
                return;
            case 4:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        q57 q57Var2 = q57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var3 = q57Var;
                                    q57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    q57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    q57Var3.getUserConfig().u(false);
                                    q57Var3.v1(q57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (q57Var3.currentAccount == mfe.w0) {
                                            q57Var3.o1(oz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    q57Var2.getMessagesStorage().a.b(new p27(q57Var2, (byte) 13));
                                    q57Var2.j0[0].clear();
                                    e38.f(q57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var4 = q57Var;
                                    q57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    q57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    q57Var4.getUserConfig().u(false);
                                    q57Var4.v1(q57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof ykc) {
                                    q57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof xkc) {
                                    xkc xkcVar = (xkc) tLObject2;
                                    q57Var2.A1(xkcVar.hash, currentTimeMillis, xkcVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var5 = q57Var;
                                    q57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    q57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    q57Var5.getUserConfig().u(false);
                                    q57Var5.v1(q57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var6 = q57Var;
                                    q57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    q57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    q57Var6.getUserConfig().u(false);
                                    q57Var6.v1(q57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        q57 q57Var2 = q57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var3 = q57Var;
                                    q57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    q57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    q57Var3.getUserConfig().u(false);
                                    q57Var3.v1(q57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (q57Var3.currentAccount == mfe.w0) {
                                            q57Var3.o1(oz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    q57Var2.getMessagesStorage().a.b(new p27(q57Var2, (byte) 13));
                                    q57Var2.j0[0].clear();
                                    e38.f(q57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var4 = q57Var;
                                    q57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    q57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    q57Var4.getUserConfig().u(false);
                                    q57Var4.v1(q57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof ykc) {
                                    q57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof xkc) {
                                    xkc xkcVar = (xkc) tLObject2;
                                    q57Var2.A1(xkcVar.hash, currentTimeMillis, xkcVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var5 = q57Var;
                                    q57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    q57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    q57Var5.getUserConfig().u(false);
                                    q57Var5.v1(q57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var6 = q57Var;
                                    q57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    q57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    q57Var6.getUserConfig().u(false);
                                    q57Var6.v1(q57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        q57 q57Var2 = q57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var3 = q57Var;
                                    q57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    q57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    q57Var3.getUserConfig().u(false);
                                    q57Var3.v1(q57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (q57Var3.currentAccount == mfe.w0) {
                                            q57Var3.o1(oz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    q57Var2.getMessagesStorage().a.b(new p27(q57Var2, (byte) 13));
                                    q57Var2.j0[0].clear();
                                    e38.f(q57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var4 = q57Var;
                                    q57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    q57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    q57Var4.getUserConfig().u(false);
                                    q57Var4.v1(q57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof ykc) {
                                    q57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof xkc) {
                                    xkc xkcVar = (xkc) tLObject2;
                                    q57Var2.A1(xkcVar.hash, currentTimeMillis, xkcVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var5 = q57Var;
                                    q57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    q57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    q57Var5.getUserConfig().u(false);
                                    q57Var5.v1(q57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var6 = q57Var;
                                    q57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    q57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    q57Var6.getUserConfig().u(false);
                                    q57Var6.v1(q57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    an.h3(new l27(q57Var, (TLRPC.TL_messages_stickerSet) tLObject, (byte) 0));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    q57Var.z1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        q57 q57Var2 = q57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var3 = q57Var;
                                    q57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    q57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    q57Var3.getUserConfig().u(false);
                                    q57Var3.v1(q57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (q57Var3.currentAccount == mfe.w0) {
                                            q57Var3.o1(oz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    q57Var2.getMessagesStorage().a.b(new p27(q57Var2, (byte) 13));
                                    q57Var2.j0[0].clear();
                                    e38.f(q57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var4 = q57Var;
                                    q57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    q57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    q57Var4.getUserConfig().u(false);
                                    q57Var4.v1(q57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof ykc) {
                                    q57Var2.A1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof xkc) {
                                    xkc xkcVar = (xkc) tLObject2;
                                    q57Var2.A1(xkcVar.hash, currentTimeMillis2, xkcVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var5 = q57Var;
                                    q57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    q57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    q57Var5.getUserConfig().u(false);
                                    q57Var5.v1(q57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    q57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    q57 q57Var6 = q57Var;
                                    q57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    q57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    q57Var6.getUserConfig().u(false);
                                    q57Var6.v1(q57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
