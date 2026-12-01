package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class es9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final ks9 b;

    public es9(ks9 ks9Var, byte b) {
        this.a = b;
        this.b = ks9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        ks9 ks9Var = this.b;
        switch (b) {
            case 0:
                if (ks9Var.A == cameraCaptureSession) {
                    ks9Var.A = null;
                    ks9Var.C = null;
                    ks9Var.m0 = false;
                    return;
                }
                return;
            default:
                if (ks9Var.z == cameraCaptureSession) {
                    ks9Var.z = null;
                    ks9Var.B = null;
                    ks9Var.P = false;
                    ks9Var.j.b("capture session closed");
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
                ks9 ks9Var = this.b;
                if (ks9Var.k0 && ks9Var.o0 != null && cameraCaptureSession.getDevice() == ks9Var.o0) {
                    ks9Var.y("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                ks9 ks9Var2 = this.b;
                if (ks9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    ks9 ks9Var3 = this.b;
                    if (device != ks9Var3.y) {
                        ks9Var2 = ks9Var3;
                    } else {
                        if (ks9Var3.z == cameraCaptureSession) {
                            ks9Var3.z = null;
                            ks9Var3.B = null;
                        }
                        if (ks9Var3.U) {
                            ks9 ks9Var4 = this.b;
                            if (ks9Var4.y != null && !ks9Var4.Y) {
                                ks9 ks9Var5 = this.b;
                                if (ks9Var5.k0) {
                                    ks9Var5.y("active session configuration failed", null, false);
                                    return;
                                } else if (ks9Var5.I == yt9.FPS_60) {
                                    ks9Var5.z("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    ks9Var5.M(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                os9 os9Var = ks9Var2.j;
                os9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        hs9 hs9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    ks9 ks9Var = this.b;
                    if (ks9Var.k0 && ks9Var.o0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        ks9 ks9Var2 = this.b;
                        CameraDevice cameraDevice = ks9Var2.o0;
                        if (device == cameraDevice && (surface = ks9Var2.u) != null && (hs9Var = ks9Var2.p0) != null) {
                            try {
                                ks9Var2.A = cameraCaptureSession;
                                ks9Var2.C = ks9Var2.u(cameraDevice, surface, hs9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                ks9 ks9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, ks9Var3.r1, ks9Var3.n);
                                ks9 ks9Var4 = this.b;
                                ks9Var4.m0 = true;
                                ks9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + ks9.x(this.b.E0));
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
                    ks9 ks9Var5 = this.b;
                    CameraDevice cameraDevice2 = ks9Var5.y;
                    if (device2 == cameraDevice2) {
                        ks9Var5.z = cameraCaptureSession;
                        try {
                            ks9Var5.F = ks9Var5.G;
                            if (cameraDevice2 != null && ks9Var5.t != null) {
                                ks9Var5.B = ks9Var5.u(cameraDevice2, ks9Var5.t, ks9Var5.g(), true, true);
                                ts9 ts9Var = this.b.v;
                                if (ts9Var != null) {
                                    Handler handler = ts9Var.u;
                                    if (ts9Var.r0 && handler != null) {
                                        handler.post(new qs9(ts9Var, (byte) 0));
                                    }
                                }
                                ks9 ks9Var6 = this.b;
                                if (ks9Var6.k0 && ks9Var6.q0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (ks9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = ks9Var6.z;
                                CaptureRequest.Builder builder = ks9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), ks9Var6.r1, ks9Var6.n);
                                }
                                ks9 ks9Var7 = this.b;
                                if (ks9Var7.k0) {
                                    ks9Var7.l0 = true;
                                }
                                if (!z) {
                                    ks9Var7.W = false;
                                }
                                if (z2) {
                                    ks9Var7.V = false;
                                }
                                ks9Var7.X = z2;
                                os9 os9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(ks9.x(this.b.E0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(ks9.x(this.b.C0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + ks9.x(this.b.F0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                os9Var.b(sb.toString());
                                ks9 ks9Var8 = this.b;
                                ks9Var8.c.post(new zr9(ks9Var8, (byte) 4));
                                ks9 ks9Var9 = this.b;
                                xm8 xm8Var = ks9Var9.k;
                                wt9 wt9Var = ks9Var9.F;
                                xt9 xt9Var = ks9Var9.H;
                                yt9 yt9Var = ks9Var9.I;
                                Size size = ks9Var9.q;
                                ks9 ks9Var10 = this.b;
                                ((du9) xm8Var.b).i.post(new yu6(xm8Var, new gs9(wt9Var, xt9Var, yt9Var, size, ks9Var10.N, ks9Var10.E()), z2, (byte) 20));
                                ks9 ks9Var11 = this.b;
                                if (z) {
                                    ks9Var11.n();
                                    return;
                                }
                                wt9 wt9Var2 = ks9Var11.E;
                                ks9 ks9Var12 = this.b;
                                if (wt9Var2 != ks9Var12.F) {
                                    ks9Var12.Y(ks9Var12.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            ks9 ks9Var13 = this.b;
                            if (ks9Var13.k0) {
                                ks9Var13.y("active request submission failed", e2, false);
                                return;
                            } else if (ks9Var13.I == yt9.FPS_60) {
                                ks9Var13.z("60 fps request submission rejected", e2);
                                return;
                            } else {
                                ks9Var13.M(e2);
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
