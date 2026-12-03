package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class ts9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final zs9 b;

    public ts9(zs9 zs9Var, byte b) {
        this.a = b;
        this.b = zs9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        zs9 zs9Var = this.b;
        switch (b) {
            case 0:
                if (zs9Var.A == cameraCaptureSession) {
                    zs9Var.A = null;
                    zs9Var.C = null;
                    zs9Var.m0 = false;
                    return;
                }
                return;
            default:
                if (zs9Var.z == cameraCaptureSession) {
                    zs9Var.z = null;
                    zs9Var.B = null;
                    zs9Var.P = false;
                    zs9Var.j.b("capture session closed");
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
                zs9 zs9Var = this.b;
                if (zs9Var.k0 && zs9Var.o0 != null && cameraCaptureSession.getDevice() == zs9Var.o0) {
                    zs9Var.y("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                zs9 zs9Var2 = this.b;
                if (zs9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    zs9 zs9Var3 = this.b;
                    if (device != zs9Var3.y) {
                        zs9Var2 = zs9Var3;
                    } else {
                        if (zs9Var3.z == cameraCaptureSession) {
                            zs9Var3.z = null;
                            zs9Var3.B = null;
                        }
                        if (zs9Var3.U) {
                            zs9 zs9Var4 = this.b;
                            if (zs9Var4.y != null && !zs9Var4.Y) {
                                zs9 zs9Var5 = this.b;
                                if (zs9Var5.k0) {
                                    zs9Var5.y("active session configuration failed", null, false);
                                    return;
                                } else if (zs9Var5.I == nu9.FPS_60) {
                                    zs9Var5.z("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    zs9Var5.M(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                dt9 dt9Var = zs9Var2.j;
                dt9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        ws9 ws9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    zs9 zs9Var = this.b;
                    if (zs9Var.k0 && zs9Var.o0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        zs9 zs9Var2 = this.b;
                        CameraDevice cameraDevice = zs9Var2.o0;
                        if (device == cameraDevice && (surface = zs9Var2.u) != null && (ws9Var = zs9Var2.p0) != null) {
                            try {
                                zs9Var2.A = cameraCaptureSession;
                                zs9Var2.C = zs9Var2.u(cameraDevice, surface, ws9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                zs9 zs9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, zs9Var3.r1, zs9Var3.n);
                                zs9 zs9Var4 = this.b;
                                zs9Var4.m0 = true;
                                zs9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + zs9.x(this.b.E0));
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
                    zs9 zs9Var5 = this.b;
                    CameraDevice cameraDevice2 = zs9Var5.y;
                    if (device2 == cameraDevice2) {
                        zs9Var5.z = cameraCaptureSession;
                        try {
                            zs9Var5.F = zs9Var5.G;
                            if (cameraDevice2 != null && zs9Var5.t != null) {
                                zs9Var5.B = zs9Var5.u(cameraDevice2, zs9Var5.t, zs9Var5.g(), true, true);
                                it9 it9Var = this.b.v;
                                if (it9Var != null) {
                                    Handler handler = it9Var.u;
                                    if (it9Var.r0 && handler != null) {
                                        handler.post(new ft9(it9Var, (byte) 0));
                                    }
                                }
                                zs9 zs9Var6 = this.b;
                                if (zs9Var6.k0 && zs9Var6.q0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (zs9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = zs9Var6.z;
                                CaptureRequest.Builder builder = zs9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), zs9Var6.r1, zs9Var6.n);
                                }
                                zs9 zs9Var7 = this.b;
                                if (zs9Var7.k0) {
                                    zs9Var7.l0 = true;
                                }
                                if (!z) {
                                    zs9Var7.W = false;
                                }
                                if (z2) {
                                    zs9Var7.V = false;
                                }
                                zs9Var7.X = z2;
                                dt9 dt9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(zs9.x(this.b.E0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(zs9.x(this.b.C0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + zs9.x(this.b.F0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                dt9Var.b(sb.toString());
                                zs9 zs9Var8 = this.b;
                                zs9Var8.c.post(new os9(zs9Var8, (byte) 4));
                                zs9 zs9Var9 = this.b;
                                xc9 xc9Var = zs9Var9.k;
                                lu9 lu9Var = zs9Var9.F;
                                mu9 mu9Var = zs9Var9.H;
                                nu9 nu9Var = zs9Var9.I;
                                Size size = zs9Var9.q;
                                zs9 zs9Var10 = this.b;
                                ((su9) xc9Var.b).i.post(new rv6(xc9Var, new vs9(lu9Var, mu9Var, nu9Var, size, zs9Var10.N, zs9Var10.E()), z2, (byte) 20));
                                zs9 zs9Var11 = this.b;
                                if (z) {
                                    zs9Var11.n();
                                    return;
                                }
                                lu9 lu9Var2 = zs9Var11.E;
                                zs9 zs9Var12 = this.b;
                                if (lu9Var2 != zs9Var12.F) {
                                    zs9Var12.Y(zs9Var12.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            zs9 zs9Var13 = this.b;
                            if (zs9Var13.k0) {
                                zs9Var13.y("active request submission failed", e2, false);
                                return;
                            } else if (zs9Var13.I == nu9.FPS_60) {
                                zs9Var13.z("60 fps request submission rejected", e2);
                                return;
                            } else {
                                zs9Var13.M(e2);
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
