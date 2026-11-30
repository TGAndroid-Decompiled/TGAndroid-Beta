package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class hab implements fgb {
    public final ra9 a;
    public final bv8 b;
    public final int[] c;
    public final boolean d;
    public gab e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public hab(ra9 ra9Var, boolean z) {
        this.c = new int[2];
        this.a = ra9Var;
        this.d = z;
        this.b = null;
    }

    public static hab a(ra9 ra9Var) {
        return new hab(ra9Var, false);
    }

    @Override
    public final void D(long j, int i, c98 c98Var) {
        ArrayList arrayList;
        int i2 = 0;
        ra9 ra9Var = this.a;
        if (ra9Var != null) {
            if (ra9Var.getParent() instanceof bh3) {
                bh3 bh3Var = (bh3) ra9Var.getParent();
                if (bh3Var.k(j)) {
                    bh3Var.c0.add(c98Var);
                    return;
                } else {
                    c98Var.run();
                    return;
                }
            } else if (ra9Var.getParent() instanceof r7a) {
                r7a r7aVar = (r7a) ra9Var.getParent();
                ve4 ve4Var = r7aVar.y;
                n7a n7aVar = r7aVar.x;
                if (n7aVar != null && (arrayList = n7aVar.c) != null && ve4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            k7a k7aVar = (k7a) arrayList.get(i2);
                            if (k7aVar != null) {
                                TL_stories.StoryReaction storyReaction = k7aVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && ig3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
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
                        int K0 = ve4Var.K0();
                        int M0 = ve4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            ve4Var.g1(i2, hl.M(60.0f));
                            ra9Var.post(c98Var);
                            return;
                        }
                    }
                }
                c98Var.run();
                return;
            }
        }
        if (this.d) {
            z9b O1 = ef7.s1(wec.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            lq7.f(O1.a).k(lq7.y5, new Object[0]);
        }
        c98Var.run();
    }

    public final void b(ggb ggbVar) {
        View view = ggbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof fab) {
            int[] iArr = this.c;
            ((fab) view).b(iArr);
            ggbVar.h = iArr[0];
            ggbVar.i = iArr[1] - this.s;
        } else if (view instanceof sl0) {
            ggbVar.h = ((sl0) view).f3;
            ggbVar.i = (view.getMeasuredHeight() - ggbVar.g.getPaddingBottom()) - this.s;
        } else {
            ggbVar.h = view.getPaddingTop();
            ggbVar.i = (ggbVar.g.getMeasuredHeight() - ggbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void j(boolean z) {
        gab gabVar = this.e;
        if (gabVar != null) {
            gabVar.j(z);
        }
    }

    @Override
    public final boolean l(long j, int i, int i2, int i3, ggb ggbVar) {
        bh3 bh3Var;
        ViewGroup viewGroup;
        boolean z;
        dgb dgbVar = null;
        ggbVar.a = null;
        ggbVar.b = null;
        ggbVar.c = null;
        ggbVar.e = null;
        ra9 ra9Var = this.a;
        if (ra9Var != null && (ra9Var.getParent() instanceof bh3)) {
            bh3Var = (bh3) ra9Var.getParent();
        } else {
            bh3Var = null;
        }
        if (bh3Var != null && !bh3Var.g()) {
            viewGroup = bh3Var.r;
        } else {
            viewGroup = ra9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof ah3) {
                    ah3 ah3Var = (ah3) childAt;
                    if (ah3Var.F == j) {
                        ggbVar.a = childAt;
                        ggbVar.b = ah3Var.r;
                        ggbVar.m = ah3Var.P;
                        ggbVar.d = ah3Var.S;
                        bh3 bh3Var2 = (bh3) ah3Var.getParent().getParent();
                        ggbVar.g = bh3Var2;
                        ggbVar.i = 0.0f;
                        ggbVar.h = 0.0f;
                        ggbVar.k = 1.0f;
                        if (ah3Var.H && bh3Var2.g()) {
                            ggbVar.f = new bna(new Path(), (byte) 17);
                            return true;
                        }
                        ggbVar.f = dgbVar;
                        return true;
                    }
                } else if (childAt instanceof ag3) {
                    ag3 ag3Var = (ag3) childAt;
                    ImageReceiver imageReceiver = ag3Var.Z1;
                    sf3 sf3Var = ag3Var.v0;
                    int i5 = (ag3Var.getDialogId() > j ? 1 : (ag3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && ag3Var.W())) {
                        ggbVar.a = childAt;
                        ggbVar.m = sf3Var;
                        ggbVar.b = imageReceiver;
                        ggbVar.g = (View) ag3Var.getParent();
                        if (z2) {
                            ggbVar.l = imageReceiver;
                            boolean z3 = sf3Var.w;
                        }
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof fc2) {
                    fc2 fc2Var = (fc2) childAt;
                    if (fc2Var.getMessageObject().e1() == i) {
                        ggbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            ggbVar.c = fc2Var.T7;
                        } else {
                            ggbVar.c = fc2Var.getPhotoImage();
                        }
                        ggbVar.g = (View) fc2Var.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof fl1) {
                    fl1 fl1Var = (fl1) childAt;
                    if (fl1Var.getMessageObject().e1() == i) {
                        ggbVar.a = childAt;
                        if (fl1Var.getMessageObject().k.media.storyItem.noforwards) {
                            ggbVar.b = fl1Var.getPhotoImage();
                        } else {
                            ggbVar.c = fl1Var.getPhotoImage();
                        }
                        ggbVar.g = (View) fl1Var.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if ((childAt instanceof cna) && ra9Var != null) {
                    cna cnaVar = (cna) childAt;
                    a77 messageObject = cnaVar.getMessageObject();
                    if ((cnaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.w4() && messageObject.e1() == i2 && messageObject.l.dialogId == j)) {
                        y99 fastScroll = ra9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        ggbVar.a = childAt;
                        ggbVar.c = cnaVar.c;
                        ggbVar.e = new u78(cnaVar, fastScroll, iArr, (byte) 15);
                        ggbVar.g = (View) cnaVar.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof tec) {
                    tec tecVar = (tec) childAt;
                    if (tecVar.getDialogId() == j) {
                        mb0 mb0Var = tecVar.a;
                        ggbVar.a = mb0Var;
                        ggbVar.m = tecVar.U;
                        ggbVar.b = mb0Var.getImageReceiver();
                        ggbVar.g = (View) tecVar.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof s69) {
                    s69 s69Var = (s69) childAt;
                    de0 de0Var = s69Var.h;
                    if (s69Var.E != j) {
                        continue;
                    } else {
                        if (de0Var != null && de0Var.getImageReceiver() != null && de0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (s69Var.n == i2 && z) {
                            ggbVar.a = de0Var;
                            ggbVar.c = de0Var.getImageReceiver();
                            ggbVar.g = (View) s69Var.getParent();
                            float alphaInternal = s69Var.getAlphaInternal() * s69Var.getAlpha();
                            ggbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                ggbVar.j = paint;
                                paint.setColor(xrb.v0(xrb.h5, s69Var.getResourcesProvider()));
                            }
                            b(ggbVar);
                            return true;
                        } else if (!z) {
                            r69 r69Var = s69Var.c;
                            ggbVar.a = r69Var;
                            ggbVar.m = s69Var.F;
                            ggbVar.b = r69Var.getImageReceiver();
                            ggbVar.g = (View) s69Var.getParent();
                            float alphaInternal2 = s69Var.getAlphaInternal() * s69Var.getAlpha();
                            ggbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                ggbVar.j = paint2;
                                paint2.setColor(xrb.v0(xrb.h5, s69Var.getResourcesProvider()));
                            }
                            b(ggbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof qy8) {
                    qy8 qy8Var = (qy8) childAt;
                    if (qy8Var.getDialogId() == j) {
                        ggbVar.a = qy8Var;
                        ggbVar.m = qy8Var.w0;
                        ggbVar.b = qy8Var.r;
                        ggbVar.g = (View) qy8Var.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof t5b) {
                    t5b t5bVar = (t5b) childAt;
                    if (t5bVar.getPostInfo().b() == i2) {
                        ggbVar.a = t5bVar.getImageView();
                        ggbVar.m = t5bVar.getStoryAvatarParams();
                        ggbVar.c = t5bVar.getImageView().getImageReceiver();
                        ggbVar.g = (View) t5bVar.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else if (childAt instanceof ul6) {
                    ul6 ul6Var = (ul6) childAt;
                    if (ul6Var.getStoryItem() != null && ul6Var.getStoryItem().dialogId == j && ul6Var.getStoryItem().messageId == i) {
                        ggbVar.a = ul6Var.getAvatarImageView();
                        ggbVar.m = ul6Var.getStoryAvatarParams();
                        ggbVar.b = ul6Var.getAvatarImageView().getImageReceiver();
                        ggbVar.g = (View) ul6Var.getParent();
                        ggbVar.k = 1.0f;
                        b(ggbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                dgbVar = null;
            }
        }
        return false;
    }

    public hab(bv8 bv8Var) {
        this.c = new int[2];
        this.b = bv8Var;
        this.a = null;
    }
}
