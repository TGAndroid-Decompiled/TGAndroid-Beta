package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pv6 implements RequestDelegate {
    public final byte a;
    public final sy6 b;

    public pv6(sy6 sy6Var, byte b) {
        this.a = b;
        this.b = sy6Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        sy6 sy6Var2 = sy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var3 = sy6Var;
                                    sy6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    sy6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    sy6Var3.getUserConfig().u(false);
                                    sy6Var3.v1(sy6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (sy6Var3.currentAccount == b6f.w0) {
                                            sy6Var3.o1(yt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (emb.d(hqb.boolTrue, tLObject2)) {
                                    sy6Var2.getMessagesStorage().a.b(new fy6(sy6Var2, (byte) 13));
                                    sy6Var2.j0[0].clear();
                                    yv7.f(sy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var4 = sy6Var;
                                    sy6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    sy6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    sy6Var4.getUserConfig().u(false);
                                    sy6Var4.v1(sy6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof had) {
                                    sy6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof gad) {
                                    gad gadVar = (gad) tLObject2;
                                    sy6Var2.A1(gadVar.hash, currentTimeMillis, gadVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var5 = sy6Var;
                                    sy6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    sy6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    sy6Var5.getUserConfig().u(false);
                                    sy6Var5.v1(sy6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var6 = sy6Var;
                                    sy6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    sy6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    sy6Var6.getUserConfig().u(false);
                                    sy6Var6.v1(sy6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tL_error != null) {
                    nm.h3(new fy6(sy6Var, (byte) 11));
                    return;
                }
                sy6Var.getMessagesController().f4((ezc) tLObject, false);
                nm.h3(new fy6(sy6Var, (byte) 12));
                return;
            case 2:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        sy6 sy6Var2 = sy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var3 = sy6Var;
                                    sy6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    sy6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    sy6Var3.getUserConfig().u(false);
                                    sy6Var3.v1(sy6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (sy6Var3.currentAccount == b6f.w0) {
                                            sy6Var3.o1(yt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (emb.d(hqb.boolTrue, tLObject2)) {
                                    sy6Var2.getMessagesStorage().a.b(new fy6(sy6Var2, (byte) 13));
                                    sy6Var2.j0[0].clear();
                                    yv7.f(sy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var4 = sy6Var;
                                    sy6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    sy6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    sy6Var4.getUserConfig().u(false);
                                    sy6Var4.v1(sy6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof had) {
                                    sy6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof gad) {
                                    gad gadVar = (gad) tLObject2;
                                    sy6Var2.A1(gadVar.hash, currentTimeMillis, gadVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var5 = sy6Var;
                                    sy6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    sy6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    sy6Var5.getUserConfig().u(false);
                                    sy6Var5.v1(sy6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var6 = sy6Var;
                                    sy6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    sy6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    sy6Var6.getUserConfig().u(false);
                                    sy6Var6.v1(sy6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                nm.h3(new jy6((Object) sy6Var, (Object) tL_error, (Object) tLObject, (byte) 0));
                return;
            case 4:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        sy6 sy6Var2 = sy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var3 = sy6Var;
                                    sy6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    sy6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    sy6Var3.getUserConfig().u(false);
                                    sy6Var3.v1(sy6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (sy6Var3.currentAccount == b6f.w0) {
                                            sy6Var3.o1(yt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (emb.d(hqb.boolTrue, tLObject2)) {
                                    sy6Var2.getMessagesStorage().a.b(new fy6(sy6Var2, (byte) 13));
                                    sy6Var2.j0[0].clear();
                                    yv7.f(sy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var4 = sy6Var;
                                    sy6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    sy6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    sy6Var4.getUserConfig().u(false);
                                    sy6Var4.v1(sy6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof had) {
                                    sy6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof gad) {
                                    gad gadVar = (gad) tLObject2;
                                    sy6Var2.A1(gadVar.hash, currentTimeMillis, gadVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var5 = sy6Var;
                                    sy6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    sy6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    sy6Var5.getUserConfig().u(false);
                                    sy6Var5.v1(sy6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var6 = sy6Var;
                                    sy6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    sy6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    sy6Var6.getUserConfig().u(false);
                                    sy6Var6.v1(sy6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        sy6 sy6Var2 = sy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var3 = sy6Var;
                                    sy6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    sy6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    sy6Var3.getUserConfig().u(false);
                                    sy6Var3.v1(sy6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (sy6Var3.currentAccount == b6f.w0) {
                                            sy6Var3.o1(yt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (emb.d(hqb.boolTrue, tLObject2)) {
                                    sy6Var2.getMessagesStorage().a.b(new fy6(sy6Var2, (byte) 13));
                                    sy6Var2.j0[0].clear();
                                    yv7.f(sy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var4 = sy6Var;
                                    sy6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    sy6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    sy6Var4.getUserConfig().u(false);
                                    sy6Var4.v1(sy6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof had) {
                                    sy6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof gad) {
                                    gad gadVar = (gad) tLObject2;
                                    sy6Var2.A1(gadVar.hash, currentTimeMillis, gadVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var5 = sy6Var;
                                    sy6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    sy6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    sy6Var5.getUserConfig().u(false);
                                    sy6Var5.v1(sy6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var6 = sy6Var;
                                    sy6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    sy6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    sy6Var6.getUserConfig().u(false);
                                    sy6Var6.v1(sy6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        sy6 sy6Var2 = sy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var3 = sy6Var;
                                    sy6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    sy6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    sy6Var3.getUserConfig().u(false);
                                    sy6Var3.v1(sy6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (sy6Var3.currentAccount == b6f.w0) {
                                            sy6Var3.o1(yt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (emb.d(hqb.boolTrue, tLObject2)) {
                                    sy6Var2.getMessagesStorage().a.b(new fy6(sy6Var2, (byte) 13));
                                    sy6Var2.j0[0].clear();
                                    yv7.f(sy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var4 = sy6Var;
                                    sy6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    sy6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    sy6Var4.getUserConfig().u(false);
                                    sy6Var4.v1(sy6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof had) {
                                    sy6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof gad) {
                                    gad gadVar = (gad) tLObject2;
                                    sy6Var2.A1(gadVar.hash, currentTimeMillis, gadVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var5 = sy6Var;
                                    sy6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    sy6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    sy6Var5.getUserConfig().u(false);
                                    sy6Var5.v1(sy6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var6 = sy6Var;
                                    sy6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    sy6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    sy6Var6.getUserConfig().u(false);
                                    sy6Var6.v1(sy6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    nm.h3(new ov6(sy6Var, (TLRPC.TL_messages_stickerSet) tLObject, (byte) 0));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    sy6Var.z1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        sy6 sy6Var2 = sy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var3 = sy6Var;
                                    sy6Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    sy6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    sy6Var3.getUserConfig().u(false);
                                    sy6Var3.v1(sy6Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (sy6Var3.currentAccount == b6f.w0) {
                                            sy6Var3.o1(yt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (emb.d(hqb.boolTrue, tLObject2)) {
                                    sy6Var2.getMessagesStorage().a.b(new fy6(sy6Var2, (byte) 13));
                                    sy6Var2.j0[0].clear();
                                    yv7.f(sy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var4 = sy6Var;
                                    sy6Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    sy6Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    sy6Var4.getUserConfig().u(false);
                                    sy6Var4.v1(sy6Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof had) {
                                    sy6Var2.A1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof gad) {
                                    gad gadVar = (gad) tLObject2;
                                    sy6Var2.A1(gadVar.hash, currentTimeMillis2, gadVar.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var5 = sy6Var;
                                    sy6Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    sy6Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    sy6Var5.getUserConfig().u(false);
                                    sy6Var5.v1(sy6Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    sy6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    sy6 sy6Var6 = sy6Var;
                                    sy6Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    sy6Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    sy6Var6.getUserConfig().u(false);
                                    sy6Var6.v1(sy6Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
