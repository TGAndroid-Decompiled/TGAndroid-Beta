package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class mgb implements omb {
    public final gg9 a;
    public final r09 b;
    public final int[] c;
    public final boolean d;
    public lgb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public mgb(gg9 gg9Var, boolean z) {
        this.c = new int[2];
        this.a = gg9Var;
        this.d = z;
        this.b = null;
    }

    public static mgb a(gg9 gg9Var) {
        return new mgb(gg9Var, false);
    }

    public final void b(pmb pmbVar) {
        View view = pmbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof kgb) {
            int[] iArr = this.c;
            ((kgb) view).b(iArr);
            pmbVar.h = iArr[0];
            pmbVar.i = iArr[1] - this.s;
        } else if (view instanceof bn0) {
            pmbVar.h = ((bn0) view).g3;
            pmbVar.i = (view.getMeasuredHeight() - pmbVar.g.getPaddingBottom()) - this.s;
        } else {
            pmbVar.h = view.getPaddingTop();
            pmbVar.i = (pmbVar.g.getMeasuredHeight() - pmbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void i(boolean z) {
        lgb lgbVar = this.e;
        if (lgbVar != null) {
            lgbVar.i(z);
        }
    }

    @Override
    public final void j0(long j, int i, qe8 qe8Var) {
        ArrayList arrayList;
        int i2 = 0;
        gg9 gg9Var = this.a;
        if (gg9Var != null) {
            if (gg9Var.getParent() instanceof lj3) {
                lj3 lj3Var = (lj3) gg9Var.getParent();
                if (lj3Var.k(j)) {
                    lj3Var.c0.add(qe8Var);
                    return;
                } else {
                    qe8Var.run();
                    return;
                }
            } else if (gg9Var.getParent() instanceof ada) {
                ada adaVar = (ada) gg9Var.getParent();
                th4 th4Var = adaVar.y;
                wca wcaVar = adaVar.x;
                if (wcaVar != null && (arrayList = wcaVar.c) != null && th4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            tca tcaVar = (tca) arrayList.get(i2);
                            if (tcaVar != null) {
                                TL_stories.StoryReaction storyReaction = tcaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && si3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        int K0 = th4Var.K0();
                        int M0 = th4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            th4Var.g1(i2, bm.M(60.0f));
                            gg9Var.post(qe8Var);
                            return;
                        }
                    }
                }
                qe8Var.run();
                return;
            }
        }
        if (this.d) {
            egb O1 = oj7.s1(ilc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            uv7.f(O1.a).k(uv7.A5, new Object[0]);
        }
        qe8Var.run();
    }

    @Override
    public final boolean w(long j, int i, int i2, int i3, pmb pmbVar) {
        lj3 lj3Var;
        ViewGroup viewGroup;
        boolean z;
        mmb mmbVar = null;
        pmbVar.a = null;
        pmbVar.b = null;
        pmbVar.c = null;
        pmbVar.e = null;
        gg9 gg9Var = this.a;
        if (gg9Var != null && (gg9Var.getParent() instanceof lj3)) {
            lj3Var = (lj3) gg9Var.getParent();
        } else {
            lj3Var = null;
        }
        if (lj3Var != null && !lj3Var.g()) {
            viewGroup = lj3Var.r;
        } else {
            viewGroup = gg9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof kj3) {
                    kj3 kj3Var = (kj3) childAt;
                    if (kj3Var.F == j) {
                        pmbVar.a = childAt;
                        pmbVar.b = kj3Var.r;
                        pmbVar.m = kj3Var.P;
                        pmbVar.d = kj3Var.S;
                        lj3 lj3Var2 = (lj3) kj3Var.getParent().getParent();
                        pmbVar.g = lj3Var2;
                        pmbVar.i = 0.0f;
                        pmbVar.h = 0.0f;
                        pmbVar.k = 1.0f;
                        if (kj3Var.H && lj3Var2.g()) {
                            pmbVar.f = new ppa(new Path(), (byte) 18);
                            return true;
                        }
                        pmbVar.f = mmbVar;
                        return true;
                    }
                } else if (childAt instanceof ki3) {
                    ki3 ki3Var = (ki3) childAt;
                    ImageReceiver imageReceiver = ki3Var.Y1;
                    ci3 ci3Var = ki3Var.u0;
                    int i5 = (ki3Var.getDialogId() > j ? 1 : (ki3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && ki3Var.V())) {
                        pmbVar.a = childAt;
                        pmbVar.m = ci3Var;
                        pmbVar.b = imageReceiver;
                        pmbVar.g = (View) ki3Var.getParent();
                        if (z2) {
                            pmbVar.l = imageReceiver;
                            boolean z3 = ci3Var.w;
                        }
                        pmbVar.k = 1.0f;
                        b(pmbVar);
                        return true;
                    }
                } else if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject().f1() == i) {
                        pmbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            pmbVar.c = yd2Var.Y7;
                        } else {
                            pmbVar.c = yd2Var.getPhotoImage();
                        }
                        pmbVar.g = (View) yd2Var.getParent();
                        pmbVar.k = 1.0f;
                        b(pmbVar);
                        return true;
                    }
                } else if (childAt instanceof lm1) {
                    lm1 lm1Var = (lm1) childAt;
                    if (lm1Var.getMessageObject().f1() == i) {
                        pmbVar.a = childAt;
                        if (lm1Var.getMessageObject().k.media.storyItem.noforwards) {
                            pmbVar.b = lm1Var.getPhotoImage();
                        } else {
                            pmbVar.c = lm1Var.getPhotoImage();
                        }
                        pmbVar.g = (View) lm1Var.getParent();
                        pmbVar.k = 1.0f;
                        b(pmbVar);
                        return true;
                    }
                } else if ((childAt instanceof wsa) && gg9Var != null) {
                    wsa wsaVar = (wsa) childAt;
                    db7 messageObject = wsaVar.getMessageObject();
                    if ((wsaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.y4() && messageObject.f1() == i2 && messageObject.l.dialogId == j)) {
                        nf9 fastScroll = gg9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        pmbVar.a = childAt;
                        pmbVar.c = wsaVar.c;
                        pmbVar.e = new hd8(wsaVar, fastScroll, iArr, (byte) 15);
                        pmbVar.g = (View) wsaVar.getParent();
                        pmbVar.k = 1.0f;
                        b(pmbVar);
                        return true;
                    }
                } else if (childAt instanceof elc) {
                    elc elcVar = (elc) childAt;
                    if (elcVar.getDialogId() == j) {
                        vc0 vc0Var = elcVar.a;
                        pmbVar.a = vc0Var;
                        pmbVar.m = elcVar.U;
                        pmbVar.b = vc0Var.getImageReceiver();
                        pmbVar.g = (View) elcVar.getParent();
                        pmbVar.k = 1.0f;
                        b(pmbVar);
                        return true;
                    }
                } else if (childAt instanceof ic9) {
                    ic9 ic9Var = (ic9) childAt;
                    mf0 mf0Var = ic9Var.h;
                    if (ic9Var.E != j) {
                        continue;
                    } else {
                        if (mf0Var != null && mf0Var.getImageReceiver() != null && mf0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ic9Var.n == i2 && z) {
                            pmbVar.a = mf0Var;
                            pmbVar.c = mf0Var.getImageReceiver();
                            pmbVar.g = (View) ic9Var.getParent();
                            float alphaInternal = ic9Var.getAlphaInternal() * ic9Var.getAlpha();
                            pmbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                pmbVar.j = paint;
                                paint.setColor(gyb.u0(gyb.b5, ic9Var.getResourcesProvider()));
                            }
                            b(pmbVar);
                            return true;
                        } else if (!z) {
                            hc9 hc9Var = ic9Var.c;
                            pmbVar.a = hc9Var;
                            pmbVar.m = ic9Var.F;
                            pmbVar.b = hc9Var.getImageReceiver();
                            pmbVar.g = (View) ic9Var.getParent();
                            float alphaInternal2 = ic9Var.getAlphaInternal() * ic9Var.getAlpha();
                            pmbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                pmbVar.j = paint2;
                                paint2.setColor(gyb.u0(gyb.b5, ic9Var.getResourcesProvider()));
                            }
                            b(pmbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof k49) {
                    k49 k49Var = (k49) childAt;
                    if (k49Var.getDialogId() == j) {
                        pmbVar.a = k49Var;
                        pmbVar.m = k49Var.v0;
                        pmbVar.b = k49Var.n;
                        pmbVar.g = (View) k49Var.getParent();
                        pmbVar.k = 1.0f;
                        b(pmbVar);
                        return true;
                    }
                } else if (childAt instanceof ybb) {
                    ybb ybbVar = (ybb) childAt;
                    if (ybbVar.getPostInfo().b() == i2) {
                        pmbVar.a = ybbVar.getImageView();
                        pmbVar.m = ybbVar.getStoryAvatarParams();
                        pmbVar.c = ybbVar.getImageView().getImageReceiver();
                        pmbVar.g = (View) ybbVar.getParent();
                        pmbVar.k = 1.0f;
                        b(pmbVar);
                        return true;
                    }
                } else if (childAt instanceof hq6) {
                    hq6 hq6Var = (hq6) childAt;
                    if (hq6Var.getStoryItem() != null && hq6Var.getStoryItem().dialogId == j && hq6Var.getStoryItem().messageId == i) {
                        pmbVar.a = hq6Var.getAvatarImageView();
                        pmbVar.m = hq6Var.getStoryAvatarParams();
                        pmbVar.b = hq6Var.getAvatarImageView().getImageReceiver();
                        pmbVar.g = (View) hq6Var.getParent();
                        pmbVar.k = 1.0f;
                        b(pmbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                mmbVar = null;
            }
        }
        return false;
    }

    public mgb(r09 r09Var) {
        this.c = new int[2];
        this.b = r09Var;
        this.a = null;
    }
}
