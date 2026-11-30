package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class tp9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final yp9 b;

    public tp9(yp9 yp9Var, byte b) {
        this.a = b;
        this.b = yp9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        yp9 yp9Var = this.b;
        switch (b) {
            case 0:
                if (yp9Var.A == cameraCaptureSession) {
                    yp9Var.A = null;
                    yp9Var.C = null;
                    yp9Var.m0 = false;
                    return;
                }
                return;
            default:
                if (yp9Var.z == cameraCaptureSession) {
                    yp9Var.z = null;
                    yp9Var.B = null;
                    yp9Var.P = false;
                    yp9Var.j.b("capture session closed");
                    return;
                }
                return;
        }
    }

    @Override
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                cameraCaptureSession.close();
                yp9 yp9Var = this.b;
                if (yp9Var.k0 && yp9Var.o0 != null && cameraCaptureSession.getDevice() == yp9Var.o0) {
                    yp9Var.y("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                yp9 yp9Var2 = this.b;
                if (yp9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    yp9 yp9Var3 = this.b;
                    if (device != yp9Var3.y) {
                        yp9Var2 = yp9Var3;
                    } else {
                        if (yp9Var3.z == cameraCaptureSession) {
                            yp9Var3.z = null;
                            yp9Var3.B = null;
                        }
                        if (yp9Var3.U) {
                            yp9 yp9Var4 = this.b;
                            if (yp9Var4.y != null && !yp9Var4.Y) {
                                yp9 yp9Var5 = this.b;
                                if (yp9Var5.k0) {
                                    yp9Var5.y("active session configuration failed", null, false);
                                    return;
                                } else if (yp9Var5.I == or9.FPS_60) {
                                    yp9Var5.z("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    yp9Var5.M(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                cq9 cq9Var = yp9Var2.j;
                cq9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        wp9 wp9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    yp9 yp9Var = this.b;
                    if (yp9Var.k0 && yp9Var.o0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        yp9 yp9Var2 = this.b;
                        CameraDevice cameraDevice = yp9Var2.o0;
                        if (device == cameraDevice && (surface = yp9Var2.u) != null && (wp9Var = yp9Var2.p0) != null) {
                            try {
                                yp9Var2.A = cameraCaptureSession;
                                yp9Var2.C = yp9Var2.u(cameraDevice, surface, wp9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                yp9 yp9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, yp9Var3.r1, yp9Var3.n);
                                yp9 yp9Var4 = this.b;
                                yp9Var4.m0 = true;
                                yp9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + yp9.x(this.b.E0));
                                this.b.n();
                                return;
                            } catch (Exception e) {
                                this.b.y("standby request submission failed", e, true);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.U && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    yp9 yp9Var5 = this.b;
                    CameraDevice cameraDevice2 = yp9Var5.y;
                    if (device2 == cameraDevice2) {
                        yp9Var5.z = cameraCaptureSession;
                        try {
                            yp9Var5.F = yp9Var5.G;
                            if (cameraDevice2 != null && yp9Var5.t != null) {
                                yp9Var5.B = yp9Var5.u(cameraDevice2, yp9Var5.t, yp9Var5.g(), true, true);
                                hq9 hq9Var = this.b.v;
                                if (hq9Var != null) {
                                    Handler handler = hq9Var.u;
                                    if (hq9Var.r0 && handler != null) {
                                        handler.post(new eq9(hq9Var, (byte) 0));
                                    }
                                }
                                yp9 yp9Var6 = this.b;
                                if (yp9Var6.k0 && yp9Var6.q0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (yp9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = yp9Var6.z;
                                CaptureRequest.Builder builder = yp9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), yp9Var6.r1, yp9Var6.n);
                                }
                                yp9 yp9Var7 = this.b;
                                if (yp9Var7.k0) {
                                    yp9Var7.l0 = true;
                                }
                                if (!z) {
                                    yp9Var7.W = false;
                                }
                                if (z2) {
                                    yp9Var7.V = false;
                                }
                                yp9Var7.X = z2;
                                cq9 cq9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(yp9.x(this.b.E0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(yp9.x(this.b.C0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + yp9.x(this.b.F0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                cq9Var.b(sb.toString());
                                yp9 yp9Var8 = this.b;
                                yp9Var8.c.post(new op9(yp9Var8, (byte) 4));
                                yp9 yp9Var9 = this.b;
                                us8 us8Var = yp9Var9.k;
                                mr9 mr9Var = yp9Var9.F;
                                nr9 nr9Var = yp9Var9.H;
                                or9 or9Var = yp9Var9.I;
                                Size size = yp9Var9.q;
                                yp9 yp9Var10 = this.b;
                                ((tr9) us8Var.b).i.post(new zs6(us8Var, new vp9(mr9Var, nr9Var, or9Var, size, yp9Var10.N, yp9Var10.E()), z2, (byte) 20));
                                yp9 yp9Var11 = this.b;
                                if (z) {
                                    yp9Var11.n();
                                    return;
                                }
                                mr9 mr9Var2 = yp9Var11.E;
                                yp9 yp9Var12 = this.b;
                                if (mr9Var2 != yp9Var12.F) {
                                    yp9Var12.Y(yp9Var12.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            yp9 yp9Var13 = this.b;
                            if (yp9Var13.k0) {
                                yp9Var13.y("active request submission failed", e2, false);
                                return;
                            } else if (yp9Var13.I == or9.FPS_60) {
                                yp9Var13.z("60 fps request submission rejected", e2);
                                return;
                            } else {
                                yp9Var13.M(e2);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale capture session ignored: deviceId=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
        }
    }
}
