package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class eo extends gp {
    public final byte b;

    public eo(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                fo foVar = (fo) obj;
                if (foVar.e != f) {
                    foVar.e = f;
                    foVar.g.invalidate();
                    return;
                }
                return;
            case 1:
                ((ImageReceiver) obj).l1 = f;
                return;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                return;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                return;
            case 4:
                ((hh3) obj).setClipProgress(f);
                return;
            case 5:
                ((h31) obj).setInOutOffset(f);
                return;
            case 6:
                wu1.Yd = (int) f;
                return;
            case 7:
                ((hc2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((v77) obj).d = f;
                return;
            case 9:
                ((k42) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((iw8) obj).setCrossfadeProgress(f);
                return;
            case 12:
                i69 i69Var = (i69) obj;
                i69Var.K = f;
                i69Var.c();
                i69Var.invalidateSelf();
                return;
            case 13:
                i69 i69Var2 = (i69) obj;
                i69Var2.L = f;
                i69Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                b2a b2aVar = (b2a) obj;
                if (b2aVar.a != f) {
                    b2aVar.a = f;
                    SecretMediaViewer secretMediaViewer = b2aVar.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (b2aVar.b) {
                        kpa kpaVar = secretMediaViewer.U;
                        kpaVar.setPivotX(kpaVar.getWidth());
                        kpa kpaVar2 = secretMediaViewer.U;
                        kpaVar2.setPivotY(kpaVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.U.setScaleX(f3);
                        secretMediaViewer.U.setScaleY(f3);
                        kof kofVar = secretMediaViewer.S;
                        if (kofVar.y != f2) {
                            kofVar.y = f2;
                            kofVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (b2aVar.c) {
                        b2aVar.setTranslationY((1.0f - f) * pm.O(24.0f));
                    }
                    secretMediaViewer.T.setAlpha(f);
                    return;
                }
                return;
            case 17:
                vre vreVar = (vre) obj;
                vreVar.setAnimationProgress(f);
                vreVar.invalidate();
                return;
            case 18:
                wre wreVar = (wre) obj;
                wre.a(wreVar, f);
                wreVar.invalidate();
                return;
            case 19:
                use useVar = (use) obj;
                use.a(useVar, f);
                useVar.invalidate();
                return;
            default:
                ((fjf) obj).C0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((fo) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).l1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((hh3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((h31) obj).inOutOffset);
            case 6:
                return Float.valueOf(wu1.Yd);
            case 7:
                return Float.valueOf(((hc2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((v77) obj).d);
            case 9:
                return Float.valueOf(((k42) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((iw8) obj).W);
            case 12:
                return Float.valueOf(((i69) obj).K);
            case 13:
                return Float.valueOf(((i69) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((b2a) obj).a);
            case 17:
                return Float.valueOf(((vre) obj).s);
            case 18:
                return Float.valueOf(((wre) obj).h);
            case 19:
                return Float.valueOf(((use) obj).f);
            default:
                return Float.valueOf(((fjf) obj).x1);
        }
    }
}
